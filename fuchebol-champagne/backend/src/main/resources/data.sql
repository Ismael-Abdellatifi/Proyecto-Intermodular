-- Datos iniciales: tabla de equivalencias entre dinero real y monedas.
-- Se ejecuta en cada arranque; INSERT IGNORE evita duplicar los paquetes
-- (el nombre es único).
-- Cuanto mayor es el paquete, más monedas extra: la moneda sale más barata.
--   Pequeño  0,99 €  ->   100 monedas            (~0,99 € cada 100)
--   Mediano  4,99 €  ->   500 +  50 = 550 (+10%) (~0,91 € cada 100)
--   Grande   9,99 €  -> 1.000 + 200 = 1.200 (+20%) (~0,83 € cada 100)
--   Mega    19,99 €  -> 2.000 + 600 = 2.600 (+30%) (~0,77 € cada 100)
INSERT IGNORE INTO paquete_monedas (nombre, precio_euros, monedas, monedas_extra, activo) VALUES
    ('Pequeño',  0.99,  100,   0, true),
    ('Mediano',  4.99,  500,  50, true),
    ('Grande',   9.99, 1000, 200, true),
    ('Mega',    19.99, 2000, 600, true);

-- Planes de la suscripción Premium.
--   Mensual  4,99 € / 1 mes   -> 400 monedas al mes
--   Anual   49,99 € / 12 meses -> 500 monedas al mes (6.000 en total)
--            El anual sale a 4,17 €/mes: equivale a 2 meses gratis.
-- Además, el usuario Premium tiene el descuento de cada producto
-- (producto.descuento_premium) cuando compra en euros.
INSERT IGNORE INTO plan_suscripcion (nombre, precio_euros, duracion_meses, monedas_mensuales, activo) VALUES
    ('Premium mensual',  4.99,  1, 400, true),
    ('Premium anual',   49.99, 12, 500, true);
