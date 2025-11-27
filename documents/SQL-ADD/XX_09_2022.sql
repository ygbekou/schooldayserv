/* 20-09-2022 */

-- Requête d'insertion des reports "attestationInscriptionClass", "attestationPreInscriptionClass", "attestationInscriptionCycle" et "attestationPreInscriptionCycle" dans la table "report" pour l'affichage à l'écran
INSERT INTO REPORT (NAME, DESCRIPTION, STATUS, CATEGORY, CREATE_DATE, MOD_DATE, MOD_BY) 
VALUES ('attestationInscriptionClass', 'Attestations Inscriptions - Classe & Année', 1, 
'Attestations', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('attestationPreInscriptionClass', 'Attestations Préinscriptions - Classe & Année', 1, 
'Attestations', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('attestationInscriptionCycle', 'Attestations Inscriptions - Parcours & Année', 1, 
'Attestations', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1),
('attestationPreInscriptionCycle', 'Attestations Préinscriptions - Parcours & Année', 1, 
'Attestations', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
;

/* 22-09-2022 */
-- Changer la default valeur en Null de la colonne MOD_DATE
ALTER TABLE CYCLE MODIFY MOD_DATE TIMESTAMP NULL;
-- AJOUT DE LA COLONNE DE SPECIFICATION DES CREDITS PAR SEMESTRE/TRIMESTRE
ALTER TABLE CYCLE ADD CREDITS_PER_SEMESTER INT DEFAULT 0;
