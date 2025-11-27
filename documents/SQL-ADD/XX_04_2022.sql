/* 13-04-2022 */

-- Requête d'insertion du report "bulletinStudentLMDSchoolyearClassInvalidOrValid" dans la table "report" pour l'affichage dans à l'écran
INSERT INTO report (NAME, DESCRIPTION, STATUS, CATEGORY, CREATE_DATE, MOD_DATE, MOD_BY) 
VALUES ('bulletinStudentLMDSchoolyearClassInvalidOrValid', 'Relevés de notes validés/non validés - Classe & Année', 1, 
'Releves et Etats LMD', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
;

-- MODIFICATION DE LA COLONNE NAME DE PARAMETER POUR QU'ELLE PREND UNE CHAINE DE CARACTERE DES 20 AU PLUS
ALTER TABLE parameter MODIFY COLUMN NAME varchar(20);

-- INSERTION DE INVALID/NON VALIDES/TOUS DANS LA TABLE PARAMETER
INSERT INTO parameter (NAME, DATA_TYPE, CREATE_DATE, MOD_DATE, MOD_BY, 
DISPLAY_NAME, INPUT_TYPE, PARAMETER_SQL, PARAMETER_VALUES, MAX_LENGTH, SIZE) 
VALUES 
('invalidOrValidOrAll', 'String', CURRENT_TIMESTAMP, '2022-04-13 00:00:00', '1', 'Uniquement (Validés, Non Validés ou Tous ? )', 'List', 
'SELECT "OUI", "VALIDES" UNION SELECT "NON", "NON VALIDES" UNION SELECT "TOUS", "TOUS" ', 
NULL, NULL, NULL)
;


/* 15-04-2022 */
-- Requête d'insertion du report "classStudentListOfOneCycle" dans la table "report" pour l'affichage dans à l'écran
INSERT INTO report (NAME, DESCRIPTION, STATUS, CATEGORY, CREATE_DATE, MOD_DATE, MOD_BY) 
VALUES ('classStudentListOfOneCycle', 'Liste des élèves - Parcours & Année', 1, 
'Autres', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
;