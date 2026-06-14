-- ============================================================================
-- SQL SCRIPTS FOR HEALTH APP - STORED PROCEDURES, TRIGGERS, VIEWS, CONSTRAINTS
-- ============================================================================

USE health_app;
GO

-- ============================================================================
-- 1. STORED PROCEDURE & TRANSACTION: sp_delete_user_transaction
-- Nghiệp vụ xóa tài khoản: Đảm bảo xóa sạch dữ liệu nhật ký liên quan 
-- ở tất cả các bảng con trong một transaction, rollback nếu có lỗi xảy ra.
-- ============================================================================
IF EXISTS (SELECT * FROM sys.objects WHERE type = 'P' AND name = 'sp_delete_user_transaction')
BEGIN
    DROP PROCEDURE sp_delete_user_transaction;
END;
GO

CREATE PROCEDURE sp_delete_user_transaction
    @userId INT
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRANSACTION;
    BEGIN TRY
        -- 1. Xóa nhật ký nước uống
        DELETE FROM water_logs WHERE user_id = @userId;
        
        -- 2. Xóa nhật ký giấc ngủ
        DELETE FROM sleeps WHERE user_id = @userId;
        
        -- 3. Xóa nhật ký hoạt động
        DELETE FROM activities WHERE user_id = @userId;
        
        -- 4. Xóa nhật ký dinh dưỡng
        DELETE FROM nutrition_logs WHERE user_id = @userId;
        
        -- 5. Xóa nhật ký sinh hiệu
        DELETE FROM body_measurements WHERE user_id = @userId;
        
        -- 6. Xóa profile chi tiết
        DELETE FROM end_users WHERE user_id = @userId;
        
        -- 7. Xóa liên kết quyền roles
        DELETE FROM user_roles WHERE user_id = @userId;
        
        -- 8. Xóa tài khoản chính
        DELETE FROM users WHERE id = @userId;

        COMMIT TRANSACTION;
    END TRY
    BEGIN CATCH
        ROLLBACK TRANSACTION;
        DECLARE @ErrorMessage NVARCHAR(4000) = ERROR_MESSAGE();
        RAISERROR(@ErrorMessage, 16, 1);
    END CATCH
END;
GO

-- ============================================================================
-- 2. TRIGGER: trg_auto_calculate_calories
-- Trigger tự động tính toán calo tiêu thụ dựa trên số bước chân sau khi Insert/Update
-- ============================================================================
IF EXISTS (SELECT * FROM sys.triggers WHERE name = 'trg_auto_calculate_calories')
BEGIN
    DROP TRIGGER trg_auto_calculate_calories;
END;
GO

CREATE TRIGGER trg_auto_calculate_calories
ON activities
AFTER INSERT, UPDATE
AS
BEGIN
    SET NOCOUNT ON;
    UPDATE a
    SET a.calories_burned = i.steps * 0.04
    FROM activities a
    JOIN inserted i ON a.id = i.id
    WHERE i.calories_burned = 0 OR i.calories_burned IS NULL;
END;
GO

-- ============================================================================
-- 3. VIEW: v_user_health_overview
-- View tổng hợp thông tin sức khỏe cơ bản của toàn bộ người dùng kèm chỉ số BMI tự tính toán
-- ============================================================================
IF EXISTS (SELECT * FROM sys.views WHERE name = 'v_user_health_overview')
BEGIN
    DROP VIEW v_user_health_overview;
END;
GO

CREATE VIEW v_user_health_overview AS
SELECT 
    u.id AS user_id,
    u.name AS username,
    u.email,
    eu.gender,
    eu.height,
    eu.weight,
    (eu.weight / POWER(eu.height / 100.0, 2)) AS calculated_bmi
FROM users u
LEFT JOIN end_users eu ON u.id = eu.user_id;
GO

-- ============================================================================
-- 4. CHECK CONSTRAINTS: Ràng buộc tính toàn vẹn dữ liệu
-- Ràng buộc kiểm tra các trường số nguyên dương hợp lệ trực tiếp trên DBMS
-- ============================================================================

-- Ràng buộc chiều cao hợp lệ (10cm - 300cm)
IF NOT EXISTS (SELECT * FROM sys.check_constraints WHERE name = 'CHK_Height')
BEGIN
    ALTER TABLE end_users ADD CONSTRAINT CHK_Height CHECK (height >= 10.0 AND height <= 300.0);
END;

-- Ràng buộc cân nặng hợp lệ (2kg - 500kg)
IF NOT EXISTS (SELECT * FROM sys.check_constraints WHERE name = 'CHK_Weight')
BEGIN
    ALTER TABLE end_users ADD CONSTRAINT CHK_Weight CHECK (weight >= 2.0 AND weight <= 500.0);
END;

-- Ràng buộc lượng nước uống hợp lệ (0ml - 10000ml)
IF NOT EXISTS (SELECT * FROM sys.check_constraints WHERE name = 'CHK_WaterAmount')
BEGIN
    ALTER TABLE water_logs ADD CONSTRAINT CHK_WaterAmount CHECK (amount >= 0 AND amount <= 10000);
END;

-- Ràng buộc số bước chân hợp lệ (>= 0)
IF NOT EXISTS (SELECT * FROM sys.check_constraints WHERE name = 'CHK_Steps')
BEGIN
    ALTER TABLE activities ADD CONSTRAINT CHK_Steps CHECK (steps >= 0);
END;
GO
