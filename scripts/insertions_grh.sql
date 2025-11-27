--
-- Déchargement des données de la table `fiscal_year`
--
INSERT INTO `fiscal_year` (`FISCAL_YEAR_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `CODE`, `END_YEARD`, `START_YEARD`, `PAYPARAMETER_PAY_PARAMETER_ID`) VALUES
(8, '2020-03-06 11:21:43', '2020-03-06 11:22:00', 1, '2020', '2020-12-31', '2020-01-01', NULL);
-- --------------------------------------------------------
--
-- Déchargement des données de la table `avantage_type`
--
INSERT INTO `avantage_type` (`AVANTAGE_TYPE_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `CODE`, `WORDING`, `DESCRIPTION`) VALUES
(1, '2020-03-06 09:23:14', '2020-03-31 23:45:50', 1, 'PRM', 'Primes', NULL),
(2, '2020-03-06 09:25:50', '2020-03-31 23:46:01', 1, 'IND', 'Indemnités', '<p>Les indemnités des employés.</p>'),
(3, '2020-03-31 23:47:26', '2020-03-31 23:47:26', 1, 'INS', 'Assurence', NULL);
-- ----------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `avantage`
--
INSERT INTO `avantage` (`AVANTAGE_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `CODE`, `WORDING`, `AVANTAGE_TYPE_ID`, `DESCRIPTION`) VALUES
(1, '2020-03-06 09:55:40', '2020-03-06 09:55:40', 1, 'PRM-L', 'Prime de Logement', 1, '<p>Prime de Logement des employés.</p>'),
(2, '2020-03-30 16:56:31', '2020-03-31 23:54:24', 1, 'PRM-R', 'Prime de responsabilité', 1, NULL),
(3, '2020-03-06 11:29:35', '2020-03-31 23:53:00', 1, 'IND-T', 'Indemnité de transport ', 2, '<p>Indemnité 01 des employés.</p>');
-- ---------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `pay_parameter_type`
--
INSERT INTO `pay_parameter_type` (`PAY_PARAMETER_TYPE_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `WORDING`, `CODE`) VALUES
(7, '2020-03-31 21:48:09', '2020-03-31 21:48:09', 1, 'Pourcentage', 'PRCT'),
(4, '2020-03-31 21:43:26', '2020-03-31 21:43:26', 1, 'Montant', 'MTN'),
(6, '2020-03-31 21:44:53', '2020-03-31 21:44:53', 1, 'Valeur', 'VAL');
-- ------------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `pay_parameter`
--
INSERT INTO `pay_parameter` (`PAY_PARAMETER_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `CODE`, `WORDING`, `STATUS`, `PAY_PARAMETER_TYPE`) VALUES
(4, '2020-03-24 22:18:11', '2020-03-25 22:18:11', NULL, 'IRPP', 'Taux d\'abattement de l\'impôt sur le revenu des personnes physiques', 1, 7),
(5, '2020-03-26 22:24:07', NULL, NULL, 'CNSS-EMP', 'CNSS', 1, 7),
(6, '2020-03-25 22:25:09', NULL, NULL, 'CNSS-PAT', 'Charge Sociale', 1, 7),
(8, '2020-03-26 22:43:49', '2020-03-31 22:49:06', 0, 'CHARG', 'Montant de prise en charge', 1, 4);
-- ---------------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `fiscal_year_pay_parameter`
--
INSERT INTO `fiscal_year_pay_parameter` (`PAY_PARAMETER_TYPE_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `FISCAL_YEAR_ID`, `PAY_PARAMETER_ID`, `VALUE`) VALUES
(5, '2020-03-30 17:08:07', '2020-03-30 17:08:07', 1, 8, 3, 4),
(6, '2020-03-31 22:53:05', '2020-03-31 22:53:05', 1, 8, 4, 72),
(7, '2020-03-31 22:53:52', '2020-03-31 22:53:52', 1, 8, 5, 4),
(8, '2020-03-31 23:17:05', '2020-03-31 23:17:05', 1, 8, 6, 17);
-- -----------------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `contrat_type`
--
INSERT INTO `contrat_type` (`CONTRACT_TYPE_ID`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `WORDING`, `CODE`) VALUES
(1, '2020-03-05 17:42:29', '2020-03-06 08:40:23', 1, 'Contrat à Durée Déterminée', 'CDD'),
(2, '2020-03-05 17:58:43', '2020-03-05 17:58:43', 1, 'Contrat à Durée Indéterminée', 'CDI');
-- -------------------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `employee_document_type`
--
INSERT INTO `employee_document_type` (`EMPLOYEE_DOCUMENT_TYPE_ID`, `CODE`, `NAME`, `DESCRIPTION`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`, `STATUS`) VALUES
(1, 'CT', 'Certificat de Nationalité', NULL, '2020-03-26 16:38:13', '2020-03-26 17:09:03', 1, 1),
(2, 'PI', 'Photo d\'identité', NULL, '2020-03-26 17:07:22', '2020-03-26 17:07:22', 1, 1),
(3, 'PSS', 'Passport', '<p>Passport des employés.</p>', '2020-03-26 17:07:59', '2020-03-26 17:07:59', 1, 1),
(4, 'CN', 'Certificat de naissance', NULL, '2020-03-26 17:08:46', '2020-03-26 17:08:46', 1, 1),
(6, 'CV', 'curriculum vitae', NULL, '2020-03-30 16:53:05', '2020-03-31 21:33:16', 1, 1);
-- -------------------------------------------------------------------------------------------------------------------------------------------
--
-- Déchargement des données de la table `paiement_mode`
--
INSERT INTO `paiement_mode` (`PAIEMENT_MODE_ID`, `CODE`, `WORDING`, `DESCRIPTION`, `STATUS`, `CREATE_DATE`, `MOD_DATE`, `MOD_BY`) VALUES
(1, 'VIR', 'VIREMENTS', '<p>Paiement par virement.</p>', NULL, '2020-03-30 12:31:32', '2020-03-30 12:31:32', 1),
(2, 'CH', 'CHEQUES', '<p>Paiements par chèque.</p>', NULL, '2020-03-30 12:31:56', '2020-03-30 12:32:09', 1);
-- -------------------------------------------------------------------------------------------------------------------------------------------
