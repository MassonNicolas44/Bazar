-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 13-05-2026 a las 01:36:51
-- Versión del servidor: 9.1.0
-- Versión de PHP: 8.1.31

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET FOREIGN_KEY_CHECKS=0;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bazar`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

DROP TABLE IF EXISTS `cliente`;
CREATE TABLE IF NOT EXISTS `cliente` (
  `id_cliente` bigint NOT NULL AUTO_INCREMENT,
  `apellido` varchar(255) DEFAULT NULL,
  `dni` varchar(255) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`id_cliente`, `apellido`, `dni`, `nombre`) VALUES
(1, 'Mendez', '45684234', 'Juan'),
(2, 'Sanchez', '87654123', 'Pedro'),
(3, 'Estevez', '87654879', 'Sandra'),
(4, 'Galle', '1265478', 'Alfredo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_producto`
--

DROP TABLE IF EXISTS `detalle_producto`;
CREATE TABLE IF NOT EXISTS `detalle_producto` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cantidad_producto` double DEFAULT NULL,
  `precio` double DEFAULT NULL,
  `codigo_producto` bigint DEFAULT NULL,
  `codigo_venta` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKgviaj121bqj0phgltjb397dfd` (`codigo_producto`),
  KEY `FKlw7r8jrouhi81x20u8fwofcw0` (`codigo_venta`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `detalle_producto`
--

INSERT INTO `detalle_producto` (`id`, `cantidad_producto`, `precio`, `codigo_producto`, `codigo_venta`) VALUES
(1, 2, 2.5, 1, 1),
(2, 4, 2, 3, 1),
(3, 2, 2.5, 1, 2),
(4, 4, 2, 3, 2),
(7, 2, 2.5, 1, 4),
(8, 4, 2, 3, 4),
(11, 5, 2.5, 1, 6),
(12, 5, 2, 3, 6),
(17, 2.2, 10, 1, 3),
(18, 6, 5, 3, 3),
(19, 1, 5, 8, 3),
(30, 1.5, 5, 8, 8);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

DROP TABLE IF EXISTS `producto`;
CREATE TABLE IF NOT EXISTS `producto` (
  `codigo_producto` bigint NOT NULL AUTO_INCREMENT,
  `cantidad_disponible` double DEFAULT NULL,
  `costo` double DEFAULT NULL,
  `marca` varchar(255) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`codigo_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`codigo_producto`, `cantidad_disponible`, `costo`, `marca`, `nombre`) VALUES
(1, 22, 2.5, 'ABC', 'Cerveza'),
(2, 10, 5, 'GF2', 'Cerveza'),
(3, 15, 2, 'La pepa', 'Fideos'),
(4, 30, 3.5, 'Eche', 'Fideos'),
(7, 3, 2, 'Gaer', 'Arroz'),
(8, 4, 5, 'Parch', 'Arroz');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `venta`
--

DROP TABLE IF EXISTS `venta`;
CREATE TABLE IF NOT EXISTS `venta` (
  `codigo_venta` bigint NOT NULL AUTO_INCREMENT,
  `fecha_venta` date DEFAULT NULL,
  `total` double DEFAULT NULL,
  `un_cliente_id_cliente` bigint DEFAULT NULL,
  PRIMARY KEY (`codigo_venta`),
  KEY `FKol1tkd9uhjht7n3x6dnauqjr2` (`un_cliente_id_cliente`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Volcado de datos para la tabla `venta`
--

INSERT INTO `venta` (`codigo_venta`, `fecha_venta`, `total`, `un_cliente_id_cliente`) VALUES
(1, '2026-04-27', 13, 2),
(2, '2026-04-27', 13, 2),
(3, '2026-04-20', 57, 3),
(4, '2026-04-27', 13, 2),
(6, '2026-04-27', 22.5, 2),
(8, '2026-04-30', 7.5, 1);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalle_producto`
--
ALTER TABLE `detalle_producto`
  ADD CONSTRAINT `FKgviaj121bqj0phgltjb397dfd` FOREIGN KEY (`codigo_producto`) REFERENCES `producto` (`codigo_producto`),
  ADD CONSTRAINT `FKlw7r8jrouhi81x20u8fwofcw0` FOREIGN KEY (`codigo_venta`) REFERENCES `venta` (`codigo_venta`);

--
-- Filtros para la tabla `venta`
--
ALTER TABLE `venta`
  ADD CONSTRAINT `FKol1tkd9uhjht7n3x6dnauqjr2` FOREIGN KEY (`un_cliente_id_cliente`) REFERENCES `cliente` (`id_cliente`);
SET FOREIGN_KEY_CHECKS=1;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
