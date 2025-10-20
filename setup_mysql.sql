-- =====================================================
-- SCRIPT DE CONFIGURACIÓN MYSQL PARA HOSPITAL APP
-- =====================================================
-- Desarrollado por: Marlon Livia
-- Proyecto: Evaluación 2 - Hospital Salud
-- =====================================================

-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS HospitalDB 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE HospitalDB;

-- Verificar que la base de datos se creó correctamente
SHOW DATABASES;

-- Mostrar información de la base de datos
SELECT 'Base de datos HospitalDB creada exitosamente' AS Status;

-- =====================================================
-- NOTAS IMPORTANTES:
-- =====================================================
-- 1. La aplicación Spring Boot creará automáticamente 
--    todas las tablas necesarias
-- 2. No es necesario crear tablas manualmente
-- 3. La configuración está en application.properties
-- 4. Usuario por defecto: root, sin contraseña
-- =====================================================
