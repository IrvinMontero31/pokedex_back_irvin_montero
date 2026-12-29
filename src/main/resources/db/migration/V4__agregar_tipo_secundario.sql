ALTER TABLE pokemon ADD COLUMN tipo_secundario VARCHAR(30);

ALTER TABLE pokemon ADD CONSTRAINT tipos_distintos CHECK (tipo_secundario <> tipo);

UPDATE pokemon SET tipo = 'Normal', tipo_secundario = 'Volador' WHERE nombre = 'Pidgeot';
UPDATE pokemon SET tipo_secundario = 'Volador'  WHERE nombre = 'Charizard';
UPDATE pokemon SET tipo_secundario = 'Veneno'   WHERE nombre = 'Vileplume';
UPDATE pokemon SET tipo_secundario = 'Psíquico' WHERE nombre IN ('Starmie', 'Exeggutor');
UPDATE pokemon SET tipo_secundario = 'Roca'     WHERE nombre = 'Rhydon';
UPDATE pokemon SET tipo_secundario = 'Tierra'   WHERE nombre IN ('Geodude', 'Onix', 'Graveler');