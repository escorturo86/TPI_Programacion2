-- Poblado de tablas con 10.000 filas y chequeos básicos
USE tfi_producto;

SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE producto;
TRUNCATE TABLE codigo_barras;
SET FOREIGN_KEY_CHECKS = 1;

SET SESSION cte_max_recursion_depth = 10000;

-- Insertar códigos 1..10000 con valores de 13 dígitos
INSERT INTO codigo_barras (id, valor)
WITH RECURSIVE seq(n) AS (
  SELECT 1
  UNION ALL
  SELECT n + 1 FROM seq WHERE n < 10000
)
SELECT n, LPAD(n, 13, '0') FROM seq;

-- Insertar 10.000 productos vinculados 1:1
INSERT INTO producto (nombre, marca, categoria, precio, peso, eliminado, codigo_barras_id)
WITH RECURSIVE seq(n) AS (
  SELECT 1
  UNION ALL
  SELECT n + 1 FROM seq WHERE n < 10000
)
SELECT 
  CONCAT('Producto ', n),
  CASE n % 5 WHEN 0 THEN 'MarcaX' WHEN 1 THEN 'MarcaY' WHEN 2 THEN 'MarcaZ' WHEN 3 THEN 'MarcaQ' ELSE 'MarcaW' END,
  CASE n % 4 WHEN 0 THEN 'Alimentos' WHEN 1 THEN 'Bebidas' WHEN 2 THEN 'Limpieza' ELSE 'Higiene' END,
  ROUND(CASE WHEN n % 10 = 0 THEN 500 + RAND()*19500 ELSE 100 + RAND()*9900 END, 2),
  ROUND(RAND()*5, 3),
  0,
  n
FROM seq;

-- Chequeos
SELECT COUNT(*) AS total_productos FROM producto;
SELECT COUNT(*) AS total_codigos FROM codigo_barras;
SELECT COUNT(*) AS productos_sin_codigo
FROM producto p
LEFT JOIN codigo_barras c ON c.id = p.codigo_barras_id
WHERE c.id IS NULL;
SELECT valor, COUNT(*) AS repeticiones
FROM codigo_barras
GROUP BY valor
HAVING COUNT(*) > 1;
SELECT COUNT(*) AS total, COUNT(DISTINCT valor) AS distintos FROM codigo_barras;
SELECT MIN(precio) AS min_precio, MAX(precio) AS max_precio, AVG(precio) AS avg_precio FROM producto;
SELECT COUNT(*) AS precios_fuera_de_rango FROM producto WHERE precio < 100 OR precio > 20000 OR precio IS NULL;
