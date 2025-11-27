-- MySQL dump 10.13  Distrib 5.6.35, for Linux (x86_64)
--
-- Host: localhost    Database: ipnetuniv
-- ------------------------------------------------------
-- Server version	5.6.35

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `ADVERTISEMENT`
--

DROP TABLE IF EXISTS `ADVERTISEMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ADVERTISEMENT` (
  `ADVERTISEMENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SPONSOR_ID` bigint(20) NOT NULL,
  `DESCRIPTION` text NOT NULL,
  `BEGIN_DATE` date NOT NULL,
  `END_DATE` date NOT NULL,
  `RATING` tinyint(4) DEFAULT NULL,
  `AMOUNT` decimal(10,0) DEFAULT NULL,
  `LINK` varchar(100) DEFAULT NULL,
  `STATUS` smallint(6) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`ADVERTISEMENT_ID`),
  KEY `SPONSOR_ID` (`SPONSOR_ID`),
  CONSTRAINT `FK_ADVERTISEMENT_1` FOREIGN KEY (`SPONSOR_ID`) REFERENCES `SPONSOR` (`SPONSOR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ADVERTISEMENT`
--

LOCK TABLES `ADVERTISEMENT` WRITE;
/*!40000 ALTER TABLE `ADVERTISEMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `ADVERTISEMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ALERT`
--

DROP TABLE IF EXISTS `ALERT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ALERT` (
  `ALERT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SUBJECT` varchar(250) NOT NULL,
  `MESSAGE` text NOT NULL,
  `NBR_DAYS` int(11) NOT NULL,
  `MOMENT` tinyint(4) DEFAULT NULL COMMENT '0-- BEFORE, 1= AFTER',
  `STATUS` tinyint(4) NOT NULL COMMENT '0-Active, 1- Inactive',
  `NBR_REPEAT` int(11) NOT NULL,
  `REPEAT_INTERVAL` int(11) NOT NULL,
  `FIRST_RUN_TIME` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `LAST_RUN_TIME` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `RUN_COUNT` int(11) DEFAULT NULL,
  `EMAILRECEIVER` tinyint(4) NOT NULL COMMENT '0-DON''T SEND TO STUDENT, 1- SEND TO STUDENT',
  `SENDTO` varchar(500) DEFAULT NULL COMMENT 'SEND TO E_MAIL',
  `DISPLAY` tinyint(4) DEFAULT NULL COMMENT '0-NO, 1 YES',
  `DAYS_DISPLAY` int(11) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `ALERT_TYPE_CODE` varchar(10) NOT NULL,
  PRIMARY KEY (`ALERT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ALERT`
--

LOCK TABLES `ALERT` WRITE;
/*!40000 ALTER TABLE `ALERT` DISABLE KEYS */;
/*!40000 ALTER TABLE `ALERT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ALERT_RECEIVER`
--

DROP TABLE IF EXISTS `ALERT_RECEIVER`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ALERT_RECEIVER` (
  `RECEIVER_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `ALERT_ID` bigint(20) NOT NULL,
  `USER_ID` bigint(20) NOT NULL,
  `TUITION_ID` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`RECEIVER_ID`),
  KEY `ALERT_ID` (`ALERT_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `TUITION_ID` (`TUITION_ID`),
  CONSTRAINT `FK_ALERT_RECEIVER_2` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`),
  CONSTRAINT `FK_ALERT_RECEIVER_3` FOREIGN KEY (`TUITION_ID`) REFERENCES `TUITION` (`TUITION_ID`),
  CONSTRAINT `FK_STUDENT_ALERT_2` FOREIGN KEY (`ALERT_ID`) REFERENCES `ALERT` (`ALERT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ALERT_RECEIVER`
--

LOCK TABLES `ALERT_RECEIVER` WRITE;
/*!40000 ALTER TABLE `ALERT_RECEIVER` DISABLE KEYS */;
/*!40000 ALTER TABLE `ALERT_RECEIVER` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ANNOUNCE`
--

DROP TABLE IF EXISTS `ANNOUNCE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ANNOUNCE` (
  `ANNOUNCE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(100) NOT NULL,
  `DESCRIPTION` text NOT NULL,
  `BEGIN_DATE` date NOT NULL,
  `END_DATE` date NOT NULL,
  `STATUS` smallint(6) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`ANNOUNCE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ANNOUNCE`
--

LOCK TABLES `ANNOUNCE` WRITE;
/*!40000 ALTER TABLE `ANNOUNCE` DISABLE KEYS */;
/*!40000 ALTER TABLE `ANNOUNCE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ANSWER`
--

DROP TABLE IF EXISTS `ANSWER`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ANSWER` (
  `ANSWER_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `ANSWER_SEQ` mediumint(9) NOT NULL,
  `BODY` text NOT NULL,
  `QUESTION_ID` bigint(20) NOT NULL,
  `IS_CORRECT` tinyint(4) NOT NULL DEFAULT '0' COMMENT '1 = YES, 0 = No',
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`ANSWER_ID`),
  KEY `QUESTION_ID` (`QUESTION_ID`),
  CONSTRAINT `FK_ANSWER_1` FOREIGN KEY (`QUESTION_ID`) REFERENCES `QUESTION` (`QUESTION_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='ANSWER';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ANSWER`
--

LOCK TABLES `ANSWER` WRITE;
/*!40000 ALTER TABLE `ANSWER` DISABLE KEYS */;
/*!40000 ALTER TABLE `ANSWER` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ASSIGNMENT_FILE`
--

DROP TABLE IF EXISTS `ASSIGNMENT_FILE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ASSIGNMENT_FILE` (
  `ASSIGNMENT_FILE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `CONTENT` longblob NOT NULL,
  `NAME` varchar(200) NOT NULL,
  `DESCRIPTION` varchar(2000) DEFAULT NULL,
  `FILE_TYPE` varchar(10) NOT NULL,
  `UPLOAD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`ASSIGNMENT_FILE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ASSIGNMENT_FILE`
--

LOCK TABLES `ASSIGNMENT_FILE` WRITE;
/*!40000 ALTER TABLE `ASSIGNMENT_FILE` DISABLE KEYS */;
/*!40000 ALTER TABLE `ASSIGNMENT_FILE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `AVERAGES`
--

DROP TABLE IF EXISTS `AVERAGES`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `AVERAGES` (
  `AVERAGE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `TERM_ID` mediumint(9) NOT NULL,
  `STUDENT_ID` bigint(20) NOT NULL,
  `TEACHER_ID` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `NBR_STUDENT` int(11) NOT NULL,
  `CLASS_NAME` varchar(50) NOT NULL,
  `CLASS_MARK` double NOT NULL,
  `CLASS_RATIO` double NOT NULL,
  `EXAM_MARK` double NOT NULL,
  `EXAM_RATIO` double NOT NULL,
  `AVERAGE_MARK` double NOT NULL,
  `MAX_MARK` int(11) NOT NULL,
  `RANK_NBR` int(11) DEFAULT NULL,
  `GRADE_NAME` varchar(50) DEFAULT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `SUBJECT_GROUP` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`AVERAGE_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  KEY `TERM_ID` (`TERM_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `IX_AVERAGES_1` (`SCHOOLYEAR_ID`,`TERM_ID`,`CLASS_NAME`),
  CONSTRAINT `FK_AVERAGES_7` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_MOYENNE_1` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_MOYENNE_3` FOREIGN KEY (`TERM_ID`) REFERENCES `TERM` (`TERM_ID`),
  CONSTRAINT `FK_MOYENNE_4` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`),
  CONSTRAINT `FK_MOYENNE_5` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`),
  CONSTRAINT `FK_MOYENNE_6` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `AVERAGES`
--

LOCK TABLES `AVERAGES` WRITE;
/*!40000 ALTER TABLE `AVERAGES` DISABLE KEYS */;
/*!40000 ALTER TABLE `AVERAGES` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `BOOK`
--

DROP TABLE IF EXISTS `BOOK`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `BOOK` (
  `BOOK_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SUBJECT_ID` bigint(20) NOT NULL,
  `DESCRIPTION` text NOT NULL,
  `BEGIN_TIME` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `END_TIME` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `STATUS` tinyint(4) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`BOOK_ID`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `BOOK`
--

LOCK TABLES `BOOK` WRITE;
/*!40000 ALTER TABLE `BOOK` DISABLE KEYS */;
/*!40000 ALTER TABLE `BOOK` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `BULLETIN`
--

DROP TABLE IF EXISTS `BULLETIN`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `BULLETIN` (
  `BULLETIN_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_ID` bigint(20) NOT NULL,
  `TERM_ID` mediumint(9) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `CLASS_NAME` varchar(50) NOT NULL,
  `GRADE_NAME` varchar(50) DEFAULT NULL,
  `RANK_NBR` int(11) NOT NULL,
  `MARK` double NOT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `NBR_STUDENT` int(11) NOT NULL,
  `MOD_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`BULLETIN_ID`),
  UNIQUE KEY `UQ_BULLETIN_1` (`SCHOOLYEAR_ID`,`TERM_ID`,`CLASS_NAME`,`STUDENT_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  KEY `TERM_ID` (`TERM_ID`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_BULLETIN_2` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`),
  CONSTRAINT `FK_BULLETIN_3` FOREIGN KEY (`TERM_ID`) REFERENCES `TERM` (`TERM_ID`),
  CONSTRAINT `FK_BULLETIN_4` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`),
  CONSTRAINT `FK_BULLETIN_5` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `BULLETIN`
--

LOCK TABLES `BULLETIN` WRITE;
/*!40000 ALTER TABLE `BULLETIN` DISABLE KEYS */;
/*!40000 ALTER TABLE `BULLETIN` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CAMPUS_IMAGE`
--

DROP TABLE IF EXISTS `CAMPUS_IMAGE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CAMPUS_IMAGE` (
  `CAMPUS_IMAGE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `PIC` varchar(50) DEFAULT 'campusimage.jpg',
  `DESCRIPTION` text NOT NULL,
  `RANK` bigint(20) DEFAULT NULL,
  `STATUS` tinyint(4) DEFAULT '1',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TITLE` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`CAMPUS_IMAGE_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CAMPUS_IMAGE`
--

LOCK TABLES `CAMPUS_IMAGE` WRITE;
/*!40000 ALTER TABLE `CAMPUS_IMAGE` DISABLE KEYS */;
INSERT INTO `CAMPUS_IMAGE` VALUES (1,'gallery_1.jpg','Ici, nos étudiants réservent les Labs, par tranche de quatre heures, pour un entrainement en groupe ou en solo, avec l’aide d’un assistant de TP',9,1,'2017-01-15 09:07:50','2017-03-01 02:41:44',1,'Salle de travaux pratiques au R+3 de la Tour C'),(2,'gallery_2.jpg','Salle de cours équipées d’ordinateurs et de Labs Cisco',6,1,'2017-01-15 09:08:50','2017-03-01 02:44:53',1,'Salle de Cours '),(3,'gallery_3.jpg','Nos étudiants accèdent aux ressources de la salle serveurs depuis n’importe quelle salle de cours',4,1,'2017-02-26 05:59:21','2017-03-01 02:47:08',1,'Salle Serveurs'),(4,'gallery_4.jpg','Ici, les étudiants réservent les Labs, pour un entrainement en groupe ou en solo',7,1,'2017-02-26 06:01:38','2017-03-01 02:54:45',1,'Salle de travaux pratiques de la MEDIATECH'),(5,'gallery_5.jpg','Ici, nos étudiants réservent les Labs, par tranche de quatre heures, pour un entrainement en groupe ou en solo, avec l’aide d’un assistant de TP',8,1,'2017-02-26 06:02:34','2017-03-01 02:41:50',1,'Salle de travaux pratiques de la MEDIATECH'),(6,'gallery_6.jpg','Cité de logements pour nos étudiants, ouverture en Janvier 2018',2,1,'2017-02-26 06:03:03','2017-03-01 02:46:50',1,'Logements'),(7,'gallery_7.jpg','Cité de logements pour nos étudiants, ouverture en Janvier 2018',3,1,'2017-02-26 06:05:37','2017-03-01 02:46:56',1,'Logements'),(8,'gallery_8.jpg','Cité de logements pour nos étudiants, ouverture en Janvier 2018',1,1,'2017-02-26 06:06:03','2017-03-01 02:46:45',1,'Logements'),(9,'gallery_9.jpg','Cité de logements pour nos étudiants, ouverture en Janvier 2018',0,1,'2017-02-26 06:06:21','2017-03-01 02:46:41',1,'Logements'),(10,'gallery_10.jpg','Salle de Cours Berkeley',10,1,'2017-02-26 06:07:00','2017-02-26 06:27:39',1,'Salle de Cours'),(11,'gallery_11.jpg','Bibliothèque',11,1,'2017-02-26 06:07:47','2017-02-26 06:27:49',1,'Bibliothèque'),(12,'gallery_12.jpg','Siege de IPNET',5,1,'2017-02-26 06:14:41','2017-03-01 02:43:00',1,'Siege');
/*!40000 ALTER TABLE `CAMPUS_IMAGE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CLASS`
--

DROP TABLE IF EXISTS `CLASS`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CLASS` (
  `CLASS_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `NBR_STUDENTS` mediumint(9) DEFAULT '0',
  `CAPACITY` mediumint(9) NOT NULL DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `RESPONSIBLE_TEACHER_ID` mediumint(9) DEFAULT NULL,
  PRIMARY KEY (`CLASS_ID`),
  UNIQUE KEY `UQ_CLASS_1` (`NAME`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  CONSTRAINT `FK_CLASS_1` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CLASS`
--

LOCK TABLES `CLASS` WRITE;
/*!40000 ALTER TABLE `CLASS` DISABLE KEYS */;
INSERT INTO `CLASS` VALUES (1,'CLASSE STEVE JOBS I',0,25,'2017-01-04 06:52:21','2017-01-08 15:09:57',1,1,NULL),(2,'CLASSE BILL GATES I',0,30,'2017-01-04 06:52:21','2017-01-08 15:55:10',1,7,NULL),(3,'CLASSE JOHN CHAMBERS I',0,40,'2017-01-04 06:52:21','2017-01-08 16:11:20',1,8,NULL),(4,'CLASSE LARRY ELLISON I',0,30,'2017-01-04 06:52:21','2017-01-08 16:12:57',1,9,NULL),(5,'CLASSE LARRY ELLISON III',0,40,'2017-01-04 06:52:21','2017-01-08 16:23:18',1,3,NULL),(6,'CLASSE LARRY ELLISON II',0,35,'2017-01-04 06:52:21','2017-01-08 16:24:04',1,13,NULL),(7,'CLASSE BILL GATES III',0,40,'2017-01-04 06:52:21','2017-01-08 16:14:12',1,5,NULL),(8,'CLASSE STEVE JOBS III',0,30,'2017-01-04 06:52:21','2017-01-08 15:11:18',1,6,NULL),(9,'CLASSE STEVE JOBS II',NULL,30,'2017-01-08 15:10:38','2017-01-08 15:49:33',1,10,NULL),(10,'CLASSE BILL GATES II',NULL,30,'2017-01-08 16:15:18','2017-01-08 16:15:18',1,11,NULL),(11,'CLASSE JOHN CHAMBERS II',NULL,30,'2017-01-08 16:21:07','2017-01-08 16:21:07',1,12,NULL),(12,'CLASSE JOHN CHAMBERS III',NULL,30,'2017-01-08 16:22:06','2017-01-08 16:22:06',1,4,NULL);
/*!40000 ALTER TABLE `CLASS` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CLASS_COUNCIL`
--

DROP TABLE IF EXISTS `CLASS_COUNCIL`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CLASS_COUNCIL` (
  `CLASS_COUNCIL_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `COUNCIL_DATE` date NOT NULL,
  `DECISIONS` text NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`CLASS_COUNCIL_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CLASS_COUNCIL`
--

LOCK TABLES `CLASS_COUNCIL` WRITE;
/*!40000 ALTER TABLE `CLASS_COUNCIL` DISABLE KEYS */;
/*!40000 ALTER TABLE `CLASS_COUNCIL` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COLLEGE`
--

DROP TABLE IF EXISTS `COLLEGE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COLLEGE` (
  `COLLEGE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `ADMISSION` text,
  `FEES` text,
  `DURATION` tinyint(4) DEFAULT NULL,
  `PIC` varchar(50) DEFAULT 'college.jpg',
  `CREDIT` mediumint(9) DEFAULT NULL,
  `OPEN_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `DESCRIPTION` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`COLLEGE_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COLLEGE`
--

LOCK TABLES `COLLEGE` WRITE;
/*!40000 ALTER TABLE `COLLEGE` DISABLE KEYS */;
INSERT INTO `COLLEGE` VALUES (1,'Licence en Réseaux, Systèmes & Sécurité','<p>La Licence professionnelle est ouverte aux candidats titulaires d’un baccalauréat scientifique ou technique pour l’accès en <span style=\"color: rgb(68, 68, 68);\">1</span><sup style=\"color: rgb(68, 68, 68);\">ère</sup>&nbsp;année.</p>','<p><span style=\"background-color: white;\">Sera disponible ultérieurement</span></p>',3,'college_1.jpg',181,'2017-10-16 00:00:00','<h2>Présentation</h2><p>Le programme de la Licence en Réseaux, Systèmes, &amp; Sécurité Informatique porte sur :&nbsp;</p><ul><li>La théorie et la pratique de la conception, le déploiement et l’administration à la fois les réseaux filaires et sans fil, y compris les technologies d\'accès Internet à large bande, ainsi que les technologies d\'interconnexion LAN/WAN&nbsp;;</li><li>Sécurité Informatique&nbsp;;</li><li>Technologies des Data Center ;</li><li>Convergence des Réseaux.</li></ul><p>En plus de la formation académique, il est offert aux étudiants de ce programme, trois cours de certifications professionnelles, un cours par an :</p><ul><li>CCNA (Administrateur Réseaux Certifié par CISCO)</li><li>MCSA Windows Server 2012 (Administrateur Système Certifié par Microsoft)</li><li>RHCSA (Administrateur Système Linux Certifié par RedHat)</li></ul><h2>Méthode Pédagogique</h2><ul><li>Présentations théoriques illustrées par des démonstrations et des simulations</li><li>Etudes de cas</li><li>Travaux pratiques en laboratoires</li><li>Ateliers dirigés</li><li>Etudes de projet.</li></ul><h2>Diplôme &amp; Spécialité</h2><p>A l’issue du cycle de formation, les étudiants sont titulaires d’un diplôme de Licence professionnelle en Network Engineering &amp; Security.</p><h2>Qualités requises</h2><ul><li>Esprit logique</li><li>Grande capacité d’analyse</li><li>Esprit d’initiative</li><li>Dynamisme</li><li>Débrouillardise</li><li>Minutie</li><li>Patience</li><li>Polyvalence</li><li>Bonne communication</li><li>Facilité à vulgariser</li><li>Esprit d’équipe</li></ul><h2>Compétences Acquises</h2><p>Les étudiants seront capables de&nbsp;:</p><ul><li>Décrire les technologies de réseau LAN et WAN couramment utilisées sur le marché, avec les avantages et les inconvénients de chacune et choisir des technologies appropriées dans une étude de cas en fonction des objectifs commerciaux.</li><li>Donner des définitions claires des protocoles ARP, ICMP, DNS, RIP, OSPF, BGP, etc et illustrer leur utilisation dans les diagrammes</li><li>Montrer à travers un exemple d\'un système de réseau fonctionnel comment tous les appareils sont utilisés pour fournir des services de données</li><li>Câbler un ensemble de dispositifs (serveurs, câbles, commutateurs et routeurs), effectuer des tests de connexions, configurer l\'adressage IP et la transmission de paquets en utilisant les commandes appropriées dans Windows, MacOS, Linux et Cisco IOS.</li><li>Décrire les méthodes d\'accès 802.11 CSMA/CA, d\'adressage, des modes de fonctionnement et des méthodes de chiffrement.</li><li>Discuter de la transition de l\'IPv4 vers IPv6 avec les aspects clés du protocole IPv6, y compris le format d\'adresse, la découverte des voisins, le routage de base et de la sécurité.</li></ul><h2>Insertion Professionnelle</h2><p><strong>Secteurs</strong></p><ul><li class=\"ql-indent-1\">Télécommunications / Informatique / Réseaux</li><li class=\"ql-indent-1\">PME-PMI dans les domaines d’activités suivants : les réseaux, les télécommunications, l’informatique</li><li class=\"ql-indent-1\">Entreprises gérant leurs propres ressources informatiques</li><li class=\"ql-indent-1\">Opérateurs de télécommunications et les fournisseurs d’accès à internet</li><li class=\"ql-indent-1\">Sociétés de services et d’ingénierie informatiques&nbsp;</li></ul><p><strong>Métiers</strong></p><ul><li class=\"ql-indent-1\">Services Techniques</li><li class=\"ql-indent-1\">Administrateur de Réseaux</li><li class=\"ql-indent-1\">Responsable d’Exploitation</li><li class=\"ql-indent-1\">Responsable sécurité</li><li class=\"ql-indent-1\">Architecte de Systèmes de Communications et d’Information</li><li class=\"ql-indent-1\">Technicien Réseaux, Systèmes et Téléphonie</li><li class=\"ql-indent-1\">Architecte de réseaux sans fil et mobiles</li><li class=\"ql-indent-1\">Administrateur système et réseaux sans fil</li><li class=\"ql-indent-1\">Architecte en sécurité des réseaux mobiles</li><li class=\"ql-indent-1\">Architecte de systèmes de communications et d’information</li></ul>','2017-01-04 06:52:21','2017-01-27 10:12:19',1),(2,'Licence en Génie Logiciel','<p>La Licence professionnelle est ouverte aux candidats titulaires d’un baccalauréat scientifique ou technique pour l’accès en <span style=\"color: rgb(68, 68, 68);\">1</span><sup style=\"color: rgb(68, 68, 68);\">ère</sup>&nbsp;année.</p>','<p><span style=\"background-color: white;\">Sera disponible ultérieurement</span></p>',3,'college_2.jpg',182,'2017-10-16 00:00:00','<h2><span style=\"color: rgb(50, 50, 50); background-color: white;\">Présentation</span></h2><p class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Le programme de la Licence en Informatique assure une formation essentielle sur les fondations de l\'informatique, les technologies de stockage de données et le traitement de l’information. Sur cette base, les étudiants seront en mesure de créer de nouvelles technologies de l\'information, de nouveaux paradigmes de l\'informatique et de nouvelles idées pour l\'application de systèmes informatiques.</span></p><p class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">En plus de la formation académique, il est offert aux étudiants de ce programme, trois cours de certifications professionnelles, un cours par an :</span></p><ul><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">OCAJP (Oracle Certified Associate, Java SE 7 Programmer)</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">MongoDB Certified Developer Associate</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">MMAD (Certified Master Mobile Application Developer)</span></li></ul><h2 class=\"ql-align-justify\"><span style=\"color: rgb(50, 50, 50); background-color: white;\">Méthode Pédagogique</span></h2><ul><li><span style=\"color: rgb(108, 108, 108); background-color: white;\">Présentations théoriques illustrées par des démonstrations et des simulations</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Etudes de cas</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Travaux pratiques en laboratoires</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Ateliers dirigés</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Etudes de projet.</span></li></ul><h2><span style=\"color: rgb(50, 50, 50); background-color: white;\">Diplôme &amp; Spécialités</span></h2><p class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">A l’issue du cycle de formation, les étudiants sont titulaires d’un diplôme de Licence professionnelle.</span></p><h2 class=\"ql-align-justify\"><span style=\"color: rgb(50, 50, 50); background-color: white;\">Qualités requises</span></h2><ul><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Débrouillardise</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Logique</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Esprit d’analyse</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Aptitudes en mathématiques</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Sens de l’organisation</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Capacité à travailler en équipe</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Persévérance</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Polyvalence</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Bonne communication</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Patience</span></li></ul><h2><span style=\"color: rgb(50, 50, 50); background-color: white;\">Compétences acquises</span></h2><ul><li><span style=\"color: rgb(108, 108, 108); background-color: white;\">Les étudiants seront capables de&nbsp;:</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Interpréter la description informelle d\'un algorithme, de traduire la description d\'un programme, et écrire des tests à déterminer si un programme résout le problème visé.</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Déterminer analytiquement le temps d\'exécution d\'un programme et valider l\'analyse expérimentale</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Sélectionnez une technique combinatoire ou statistique appropriée pour résoudre un problème analytique.</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Analyser et sélectionner un algorithme basé sur les effets des systèmes</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Résoudre un problème spécifique en sélectionnant des structures de données appropriées, les algorithmes en les personnalisant</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Établir une corrélation entre l\'entrée d\'un compilateur et sa sortie en langage assembleur.</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Écrire des programmes qui interagissent avec d\'autres processus et des bases de données</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Mettre en œuvre des systèmes qui fonctionnent sur plusieurs ordinateurs distribués.</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Critiquer un programme sur la base de sa maintenabilité et suggérer des améliorations.</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Interpréter de nouvelles API et les utiliser dans le développement d\'applications informatiques.</span></li></ul><h2><span style=\"color: rgb(50, 50, 50); background-color: white;\">Insertion Professionnelle</span></h2><p><strong style=\"color: rgb(50, 50, 50); background-color: white;\">Secteurs</strong></p><ul><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Firmes de consultants</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Institutions financières</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Entreprises de technologies de l\'information</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Sociétés paragouvernementales</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Sociétés d\'État</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Entreprises de services en informatique</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Entreprises de télécommunications</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Entreprises multimédia</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Entreprises de service public non gouvernementale</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Gouvernements </span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Établissements d\'enseignement</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Industrie du jeux vidéo</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Industrie aérospatiale</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Compagnies d\'assurances</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Centres de recherche </span></li></ul><p><strong style=\"color: rgb(50, 50, 50); background-color: white;\">Métiers</strong></p><ul><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Architecte de systèmes informatiques</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Analyste en informatique</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Administrateur de bases de données</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Gestionnaire de réseaux informatiques</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Administrateur de systèmes informatiques</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Architecte logiciel</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Programmeur et développeur de logiciel</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Analyste programmeur</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Ingénieur Informatique</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Concepteur / Développeur</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Développeur Informatique Embarquée</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Études et Développement</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Ingénieur Test et Recette</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Expert-conseil en informatique</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Développeur d’applications</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Idéateur de produits multimédias</span></li><li class=\"ql-align-justify\"><span style=\"color: rgb(108, 108, 108); background-color: white;\">Assembleur-intégrateur en multimédia</span></li></ul>','2017-01-04 06:52:21','2017-01-27 10:12:31',1),(3,'Licence en Informatique de Gestion','<p>La Licence professionnelle est ouverte aux candidats titulaires d’un baccalauréat scientifique ou technique pour l’accès en 1<sup>ère</sup> année.</p>','<p><span style=\"background-color: white;\">Sera disponible ultérieurement</span></p>',3,'college_3.jpg',181,'2017-10-16 00:00:00','<h2>Présentation</h2><p>Le programme de la Licence en Informatique de Gestion prépare les diplômés à configurer les applications afin de répondre aux besoins des entreprises. Les étudiants acquièrent des compétences liées à la sélection, la création, l\'application, l\'intégration et administration des technologies informatiques. Cette formation vous prépare à devenir habile :</p><ul><li>En programmation</li><li>Dans les réseaux et systèmes de communication</li><li>Dans les bases de données</li><li>Dans les technologies de l\'Internet et le Web</li><li>En sécurité</li><li>Dans la gestion de projet</li></ul><p>En plus de la formation académique, il est offert aux étudiants de ce programme, trois cours de certifications professionnelles, un cours par an :</p><ul><li>CCNA (Administrateur Réseaux Certifié par CISCO)</li><li>VCP (VMware Certified Profesionnal)</li><li>OCA (Oracle Certified Associate)</li></ul><h2>Méthode pédagogique</h2><p>Présentations théoriques illustrées par des démonstrations et des simulations</p><ul><li>Etudes de cas</li><li>Travaux pratiques en laboratoires</li><li>Ateliers dirigés</li><li>Etudes de projet</li></ul><h2>Diplômes &amp; spécialités</h2><p>A l’issue du cycle de formation, les étudiants sont titulaires d’un diplôme de Licence professionnelle.</p><h2>Qualités requises</h2><ul><li>Esprit logique</li><li>Grande capacité d’analyse</li><li>Esprit d’initiative</li><li>Dynamisme</li><li>Débrouillardise</li><li>Minutie</li><li>Patience</li><li>Polyvalence</li><li>Bonne communication</li><li>Facilité à vulgariser</li><li>Esprit d’équipe</li></ul><h2>Compétences acquises</h2><p>Les étudiants seront capables de&nbsp;:</p><ul><li>Sélectionner et mettre en œuvre des protocoles de communication les plus appropriés pour les besoins d\'une application.</li><li>Choisir et effectuer au moins une méthode appropriée lors de chaque étape du processus HCD.</li><li>Concevoir, mettre en œuvre et tester une base de données normalisée à partir d\'une étude de cas.</li><li>Construire un site web en utilisant un framework comprenant à la fois client et serveur.</li><li>Préparer une analyse des menaces et recommander les contremesures appropriées.</li><li>Choisir les composants logiciels et les intégrer pour créer une application de travail.</li><li>Préparer les documents techniques et les présenter publiquement pour leur projet de fin de formation.</li></ul><h2>Insertion Professionnelle</h2><p><strong>Secteurs</strong></p><ul><li>Firmes de consultants</li><li>Assurance qualité</li><li>Sécurité informatique</li><li>Compagnies d\'assurances</li><li>Entreprises de services en informatique</li><li>Universités</li><li>Entreprises de services parapubliques</li><li>Institutions financières</li><li>Industrie de l\'informatique</li><li>Gouvernements</li><li>Entreprises de télécommunications</li><li>Entreprises de technologies de l\'information</li></ul><p><strong>Métiers</strong></p><ul><li>Analyste en informatique</li><li>Administratrice, administrateur de bases de données</li><li>Expert-conseil en informatique</li><li>Chargée, chargé de projet en logiciels</li><li>Intégrateur de systèmes informatiques</li><li>Programmeur</li><li>Architecte informatique</li><li>Gestionnaire de systèmes informatiques</li></ul>','2017-01-04 06:52:21','2017-01-27 10:12:45',1),(4,'Licence en Cyber Sécurité','<p>La Licence professionnelle est ouverte aux candidats titulaires d’un baccalauréat scientifique ou technique pour l’accès en 1<sup>ère</sup> année.</p>','<p>700 000 CFA</p>',3,'college_4.jpg',181,'2017-10-16 00:00:00','<h2>Présentation</h2><p><span style=\"background-color: white;\">Le programme de Licence en Cyber Sécurité prépare les étudiants à évaluer et à gérer la sécurité du système d’information et du réseau d’une organisation, ainsi que la mise en place d’une infrastructure informatique sécurisée&nbsp;</span></p><p><span style=\"background-color: white;\">En plus de la formation académique, il est offert aux étudiants de ce programme, des cours de certification professionnelle :</span></p><ul><li>CCNA Security (Administrateur Réseaux et Sécurité Certifié par CISCO)</li><li>Certified Ethical Hacker (CEH)</li><li>MCSA Windows Server 2012</li></ul><h2>Méthode Pédagogique</h2><ul><li>Présentations théoriques illustrées par des démonstrations et des simulations</li><li>Etudes de cas</li><li>Travaux pratiques en laboratoires</li><li>Ateliers dirigés</li><li>Etudes de projet.</li></ul><h2>Diplômes &amp; Spécialités</h2><p>A l’issue du cycle de formation, les étudiants sont titulaires d’un diplôme de Licence professionnelle.</p><h2>Qualités requises</h2><ul><li>Esprit logique</li><li>Grande capacité d’analyse</li><li>Esprit d’initiative</li><li>Dynamisme</li><li>Débrouillardise</li><li>Minutie</li><li>Patience</li><li>Polyvalence</li><li>Bonne communication</li><li>Facilité à vulgariser</li><li>Esprit d’équipe</li></ul><h2>Compétence Acquises</h2><p>Les étudiants seront capables de&nbsp;:</p><ul><li>Expliquer les différences entre les trois principaux objectifs de la sécurité de l\'information: la confidentialité, l\'intégrité et la disponibilité.</li><li>Mettre en œuvre dans un environnement de laboratoire, une infrastructure de sécurité globale et intégrée qui respecte ou dépasse les meilleures pratiques actuelles.</li><li>Concevoir et rédiger des politiques de sécurité en écrivant une politique pour un environnement présenté dans une étude de cas.</li><li>Effectuer une évaluation des risques pour une organisation.</li><li>Concevoir une infrastructure de sécurité basée sur les exigences opérationnelles d\'une organisation.</li><li>Définir les politiques de réponse appropriées aux incidents de sécurité.</li><li>Identifier les faiblesses dans les éléments non techniques tels que les processus et les facteurs humains.</li><li>Effectuer des tests de pénétration pour une organisation.</li></ul><h2>Insertion Professionnelle</h2><p><strong>Secteurs</strong></p><ul><li>Télécommunications</li><li>Banques, Assurances</li><li>Entreprises gérant leurs propres ressources informatiques</li><li>Sociétés de services et d’ingénierie informatiques</li><li>Gouvernement</li></ul><p><strong>Métiers</strong></p><ul><li>Ingénieur Cybersécurité</li><li>Consultant Sécurité / Cybersécurité</li><li>Architecte Sécurité</li><li>Directeur Sécurité des Systèmes d\'Information</li><li>Responsable des systèmes d\'information</li><li>Responsable Sécurité des SI</li><li>Ingénieur Sécurité des SIC</li><li>Chef de projet Sécurité et Réseaux</li></ul>','2017-01-04 06:52:21','2017-01-27 10:12:57',1);
/*!40000 ALTER TABLE `COLLEGE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CONFIGURATION`
--

DROP TABLE IF EXISTS `CONFIGURATION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CONFIGURATION` (
  `CONFIGURATION_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `VALUE` varchar(100) DEFAULT NULL,
  `DATA_TYPE` varchar(15) DEFAULT NULL,
  `DESCRIPTION` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`CONFIGURATION_ID`),
  UNIQUE KEY `UNIQUE_CONFIGURATION` (`NAME`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CONFIGURATION`
--

LOCK TABLES `CONFIGURATION` WRITE;
/*!40000 ALTER TABLE `CONFIGURATION` DISABLE KEYS */;
INSERT INTO `CONFIGURATION` VALUES (1,'ORG_EMAIL','8666F58D90C3BDC4A73D200D7E38BBE9E3209FB85CB6A9430BE5A7F4C61E9E45','String','E-MAIL','2017-02-06 04:24:38','2017-02-27 00:33:19',1),(2,'ORG_SMTP','634FB3A1D0DC2EAD142EB2E40E126A99DCD183DE331A446DB19199C0FFFB22B6','String','SMTP','2017-02-06 04:24:38','2017-02-27 00:32:55',1),(3,'ORG_WEBSITE','2A4A082A5B7F0D3D5EEDCEA472C80B4416357EE7E1CDFD0A0E8DAF4817E1B519','String','Web site','2017-02-06 04:24:38','2017-01-04 06:52:21',1),(4,'ORG_EMAIL_PASSWORD','6F0DF709348C5369A44C73C7B38C1152','String','E-MAIL PASSWORD','2017-02-06 04:24:38','2017-02-27 00:32:36',1),(5,'ORG_NAME','1ED269581BE6CD202CEB047C291DC27881FF35FC8DFA50970B2D738B845780E7','String','Nom de l\'organisation','2017-02-06 04:24:38','2017-02-06 04:32:32',1),(6,'ORG_ADDRESS','6CE0133DA92431958AE79D2C3563B227B5C8EBF8663536D4DA7D618650C637BF','String','Adresse de l\'organisation','2017-02-06 04:24:38','2017-01-04 06:52:21',1);
/*!40000 ALTER TABLE `CONFIGURATION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COUNTRY`
--

DROP TABLE IF EXISTS `COUNTRY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COUNTRY` (
  `COUNTRY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `DOMAIN` char(2) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`COUNTRY_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=232 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COUNTRY`
--

LOCK TABLES `COUNTRY` WRITE;
/*!40000 ALTER TABLE `COUNTRY` DISABLE KEYS */;
INSERT INTO `COUNTRY` VALUES (1,'Afghanistan','AF','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(2,'Afrique du Sud','ZA','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(3,'Albanie','AL','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(4,'Algerie','DZ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(5,'Allemagne','DE','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(6,'Andorre','AD','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(7,'Angola','AO','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(8,'Anguilla','AI','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(9,'Antigua-et-Barbuda','AG','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(10,'Antilles neerlandaises','AN','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(11,'Arabie saoudite','SA','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(12,'Argentine','AR','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(13,'Armenie','AM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(14,'Aruba','AW','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(15,'Australie','AU','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(16,'Autriche','AT','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(17,'Azerbaidjan','AZ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(18,'Bahamas','BS','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(19,'Bahrein','BH','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(20,'Bangladesh','BD','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(21,'Barbade','BB','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(22,'Belau','PW','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(23,'Belgique','BE','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(24,'Belize','BZ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(25,'Benin','BJ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(26,'Bermudes','BM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(27,'Bhoutan','BT','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(28,'Bielorussie','BY','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(29,'Birmanie','MM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(30,'Bolivie','BO','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(31,'Bosnie-Herzegovine','BA','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(32,'Botswana','BW','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(33,'Bresil','BR','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(34,'Brunei','BN','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(35,'Bulgarie','BG','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(36,'Burkina Faso','BF','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(37,'Burundi','BI','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(38,'Cambodge','KH','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(39,'Cameroun','CM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(40,'Canada','CA','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(41,'Cap-Vert','CV','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(42,'Chili','CL','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(43,'Chine','CN','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(44,'Chypre','CY','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(45,'Colombie','CO','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(46,'Comores','KM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(47,'Congo','CG','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(48,'Congo (Republique democratique du )','CD','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(49,'Coree du Nord','KP','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(50,'Coree du Sud','KR','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(51,'Costa Rica','CR','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(52,'Cote d\'Ivoire','CI','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(53,'Croatie','HR','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(54,'Cuba','CU','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(55,'Danemark','DK','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(56,'Djibouti','DJ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(57,'Dominique','DM','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(58,'egypte','EG','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(59,'emirats arabes unis','AE','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(60,'equateur','EC','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(61,'erythree','ER','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(62,'Espagne','ES','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(63,'Estonie','EE','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(64,'etats-Unis','US','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(65,'ethiopie','ET','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(66,'Fidji','FJ','2017-01-04 06:52:20','2017-01-04 06:52:20',1),(67,'Finlande','FI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(68,'France','FR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(69,'Gabon','GA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(70,'Gambie','GM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(71,'Georgie','GE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(72,'Ghana','GH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(73,'Gibraltar','GI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(74,'Grece','GR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(75,'Grenade','GD','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(76,'Groenland','GL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(77,'Guadeloupe','GP','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(78,'Guam','GU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(79,'Guatemala','GT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(80,'Guinee','GN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(81,'Guinee equatoriale','GQ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(82,'Guinee-Bissao','GW','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(83,'Guyana','GY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(84,'Guyane fran?aise','GF','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(85,'Haiti','HT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(86,'Honduras','HN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(87,'Hong Kong','HK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(88,'Hongrie','HU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(89,'Ile Christmas','CX','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(90,'Ile Norfolk','NF','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(91,'Iles Cayman','KY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(92,'Iles Cook','CK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(93,'Iles des Cocos','CC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(94,'Iles Falkland','FK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(95,'Iles Feroe','FO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(96,'Iles Marshall','MH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(97,'Iles Pitcairn','PN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(98,'Iles Salomon','SB','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(99,'Iles Svalbard et Jan Mayen','SJ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(100,'Iles Turks-et-Caicos','TC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(101,'Iles Vierges americaines','VI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(102,'Iles Vierges britanniques','VG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(103,'Inde','IN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(104,'Indonesie','ID','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(105,'Iran','IR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(106,'Iraq','IQ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(107,'Irlande','IE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(108,'Islande','IS','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(109,'Israel','IL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(110,'Italie','IT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(111,'Jamaique','JM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(112,'Japon','JP','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(113,'Jordanie','JO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(114,'Kazakhstan','KZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(115,'Kenya','KE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(116,'Kirghizistan','KG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(117,'Kiribati','KI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(118,'Koweit','KW','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(119,'Laos','LA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(120,'Lesotho','LS','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(121,'Lettonie','LV','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(122,'Liban','LB','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(123,'Liberia','LR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(124,'Libye','LY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(125,'Liechtenstein','LI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(126,'Lituanie','LT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(127,'Luxembourg','LU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(128,'Macao','MO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(129,'Macedoine','MK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(130,'Madagascar','MG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(131,'Malaisie','MY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(132,'Malawi','MW','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(133,'Maldives','MV','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(134,'Mali','ML','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(135,'Malte','MT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(136,'Mariannes du Nord','MP','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(137,'Maroc','MA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(138,'Martinique','MQ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(139,'Maurice','MU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(140,'Mauritanie','MR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(141,'Mayotte','YT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(142,'Mexique','MX','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(143,'Micronesie','FM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(144,'Moldavie','MD','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(145,'Monaco','MC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(146,'Mongolie','MN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(147,'Montserrat','MS','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(148,'Mozambique','MZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(149,'Namibie','NA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(150,'Nauru','NR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(151,'Nepal','NP','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(152,'Nicaragua','NI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(153,'Niger','NE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(154,'Nigeria','NG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(155,'Nioue','NU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(156,'Norvege','NO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(157,'Nouvelle-Caledonie','NC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(158,'Nouvelle-Zelande','NZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(159,'Oman','OM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(160,'Ouganda','UG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(161,'Ouzbekistan','UZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(162,'Pakistan','PK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(163,'Panama','PA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(164,'Papouasie-Nouvelle-Guinee','PG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(165,'Paraguay','PY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(166,'Pays-Bas','NL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(167,'Perou','PE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(168,'Philippines','PH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(169,'Pologne','PL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(170,'Polynesie fran?aise','PF','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(171,'Porto Rico','PR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(172,'Portugal','PT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(173,'Qatar','QA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(174,'Republique centrafricaine','CF','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(175,'Republique dominicaine','DO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(176,'Republique tcheque','CZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(177,'Reunion','RE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(178,'Roumanie','RO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(179,'Royaume-Uni','GB','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(180,'Russie','RU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(181,'Rwanda','RW','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(182,'Sahara occidental35','EH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(183,'Saint-Christophe-et-Nieves','KN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(184,'Sainte-Helene','SH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(185,'Sainte-Lucie','LC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(186,'Saint-Marin','SM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(187,'Saint-Pierre-et-Miquelon','PM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(188,'Saint-Siege','VA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(189,'Saint-Vincent-et-les-Grenadines','VC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(190,'Salvador','SV','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(191,'Samoa','WS','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(192,'Samoa americaines','AS','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(193,'Sao Tome-et-Principe','ST','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(194,'Senegal','SN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(195,'Serbie-et-Montenegro','YU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(196,'Seychelles','SC','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(197,'Sierra Leone','SL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(198,'Singapour','SG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(199,'Slovaquie','SK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(200,'Slovenie','SI','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(201,'Somalie','SO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(202,'Soudan','SD','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(203,'Sri Lanka','LK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(204,'Suede','SE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(205,'Suisse','CH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(206,'Suriname','SR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(207,'Swaziland','SZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(208,'Syrie','SY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(209,'Tadjikistan','TJ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(210,'Taiwan','TW','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(211,'Tanzanie','TZ','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(212,'Tchad','TD','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(213,'Thailande','TH','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(214,'Timor oriental','TL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(215,'Togo','TG','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(216,'Tokelaou','TK','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(217,'Tonga','TO','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(218,'Trinite-et-Tobago','TT','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(219,'Tunisie','TN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(220,'Turkmenistan','TM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(221,'Turquie','TR','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(222,'Tuvalu','TV','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(223,'Ukraine','UA','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(224,'Uruguay','UY','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(225,'Vanuatu','VU','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(226,'Venezuela','VE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(227,'Viet Nam','VN','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(228,'Wallis-et-Futuna','WF','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(229,'Yemen','YE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(230,'Zambie','ZM','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(231,'Zimbabwe','ZW','2017-01-04 06:52:21','2017-01-04 06:52:21',1);
/*!40000 ALTER TABLE `COUNTRY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COURSE`
--

DROP TABLE IF EXISTS `COURSE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COURSE` (
  `COURSE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `GROUP_CODE` varchar(50) DEFAULT NULL,
  `CLASS_ID` mediumint(9) DEFAULT NULL,
  `TEACHER_ID` bigint(20) DEFAULT NULL,
  `MAX_MARK` double NOT NULL DEFAULT '100',
  `BEGIN_DATE` date DEFAULT NULL,
  `END_DATE` date DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `COST` double DEFAULT NULL,
  `DURATION` tinyint(4) DEFAULT NULL,
  `PREREQ` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`COURSE_ID`),
  UNIQUE KEY `IX_COURSE_1` (`TEACHER_ID`,`CLASS_ID`,`SUBJECT_ID`,`BEGIN_DATE`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `CLASS_ID` (`CLASS_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  CONSTRAINT `FK_COURSE_2` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_COURSE_3` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_COURSE_4` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=313 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COURSE`
--

LOCK TABLES `COURSE` WRITE;
/*!40000 ALTER TABLE `COURSE` DISABLE KEYS */;
INSERT INTO `COURSE` VALUES (2,3,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:16:55','2017-01-24 09:47:33',1,NULL,NULL,NULL),(4,4,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:44:12','2017-01-24 10:54:06',1,NULL,NULL,NULL),(5,5,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:45:19','2017-01-24 09:49:02',1,NULL,NULL,NULL),(6,6,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:46:06','2017-01-24 09:31:52',1,NULL,NULL,'MAT 140'),(10,10,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:48:39','2017-01-24 09:33:08',1,NULL,NULL,'CSC 242 '),(12,5,NULL,3,1,4,'1969-12-31','1969-12-31','2017-01-07 18:13:45','2017-01-09 10:55:42',1,NULL,NULL,NULL),(13,1,NULL,3,1,4,'1969-12-31','1969-12-31','2017-01-07 18:19:19','2017-01-24 13:09:02',1,NULL,NULL,'MAT 140'),(14,11,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:20:02','2017-01-24 13:10:17',1,NULL,NULL,'CSC 300'),(15,40,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:20:02','2017-01-24 12:02:12',1,NULL,NULL,'MAT 141'),(16,10,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:20:40','2017-01-24 13:09:21',1,NULL,NULL,'CSC 242'),(17,6,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:21:24','2017-01-24 13:08:23',1,NULL,NULL,'MAT 140'),(18,52,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:22:16','2017-01-24 13:08:34',1,NULL,NULL,'MAT 140'),(28,27,NULL,8,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:57:13','2017-01-09 09:13:49',1,NULL,NULL,NULL),(30,29,NULL,8,NULL,4,'1969-12-31','1969-12-31','2017-01-07 18:59:34','2017-01-24 11:25:39',1,NULL,NULL,'CNS 378  &TDC 377 &TDC 379.'),(40,12,NULL,9,NULL,4,'1969-12-31','1969-12-31','2017-01-09 08:44:21','2017-01-24 10:50:30',1,NULL,NULL,'CSC 300  & MAT 140'),(46,13,NULL,9,NULL,4,'1969-12-31','1969-12-31','2017-01-09 08:48:40','2017-01-24 10:52:03',1,NULL,NULL,'CSC 373'),(47,14,NULL,9,NULL,4,'1969-12-31','1969-12-31','2017-01-09 08:50:00','2017-01-24 10:53:45',1,NULL,NULL,NULL),(51,20,NULL,9,NULL,4,'1969-12-31','1969-12-31','2017-01-09 08:55:51','2017-01-24 10:59:46',1,NULL,NULL,'TDC 365'),(57,31,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 09:49:56','2017-01-24 08:06:49',1,NULL,NULL,NULL),(58,32,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 09:54:38','2017-01-24 07:48:41',1,NULL,NULL,'IT 130'),(59,34,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 09:55:28','2017-01-24 07:53:11',1,NULL,NULL,'IT 231'),(60,33,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 09:56:26','2017-01-24 07:50:57',1,NULL,NULL,'IT 130'),(61,3,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 09:57:42','2017-01-24 08:06:25',1,NULL,NULL,NULL),(62,4,NULL,2,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:05:27','2017-01-24 08:06:58',1,NULL,NULL,NULL),(66,40,NULL,10,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:15:13','2017-01-24 08:11:38',1,NULL,NULL,'MAT 130'),(68,36,NULL,10,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:25:58','2017-01-24 08:09:36',1,NULL,NULL,'IT 212'),(70,38,NULL,10,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:27:45','2017-01-24 08:10:18',1,NULL,NULL,NULL),(71,39,NULL,10,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:29:13','2017-01-24 08:10:55',1,NULL,NULL,'IT 232'),(77,45,NULL,7,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:41:13','2017-01-24 08:34:36',1,NULL,NULL,'IT 211'),(80,48,NULL,7,NULL,4,'1969-12-31','1969-12-31','2017-01-09 10:43:48','2017-01-24 08:35:27',1,NULL,NULL,'IT 232'),(88,13,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-09 11:35:32','2017-01-24 13:13:07',1,NULL,NULL,'CSC 373'),(89,57,NULL,11,NULL,4,NULL,NULL,'2017-01-09 11:36:42','2017-01-09 11:36:42',1,NULL,NULL,NULL),(90,54,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-09 11:37:19','2017-01-24 13:13:56',1,NULL,NULL,'CSC 301 & CSC 373'),(92,17,NULL,11,NULL,4,NULL,NULL,'2017-01-09 11:38:28','2017-01-09 11:38:28',1,NULL,NULL,NULL),(102,6,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-09 14:56:44','2017-01-24 11:59:59',1,NULL,NULL,'MAT 140'),(103,31,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-09 14:59:07','2017-01-23 10:50:11',1,NULL,NULL,NULL),(104,3,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:01:24','2017-01-23 10:50:19',1,NULL,NULL,NULL),(105,4,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:02:29','2017-01-23 10:50:25',1,NULL,NULL,NULL),(106,5,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:03:06','2017-01-23 10:50:41',1,NULL,NULL,NULL),(109,40,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:06:38','2017-01-24 13:09:44',1,NULL,NULL,'MAT 140b'),(113,67,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:27:57','2017-01-24 12:02:32',1,NULL,NULL,'TDC 311 et IT 263'),(114,14,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:29:32','2017-01-23 10:51:28',1,NULL,NULL,NULL),(115,57,NULL,6,NULL,4,NULL,NULL,'2017-01-09 15:36:02','2017-01-09 15:36:02',1,NULL,NULL,NULL),(117,22,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:38:27','2017-01-24 12:03:42',1,NULL,NULL,'TDC 311'),(118,69,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:39:13','2017-01-23 11:03:26',1,NULL,NULL,NULL),(125,19,NULL,5,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:48:14','2017-01-24 12:04:51',1,NULL,NULL,'TDC 365'),(126,75,NULL,5,NULL,4,'1969-12-31','1969-12-31','2017-01-09 15:49:16','2017-01-24 12:05:54',1,NULL,NULL,'TDC 365'),(131,2,NULL,1,NULL,4,NULL,NULL,'2017-01-10 09:43:38','2017-01-10 09:43:38',1,NULL,NULL,NULL),(136,1,NULL,4,NULL,4,'1969-12-31','1969-12-31','2017-01-23 10:31:00','2017-01-24 12:00:42',1,NULL,NULL,'MAT 140'),(137,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:09','2017-01-23 10:31:09',1,NULL,NULL,NULL),(138,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:09','2017-01-23 10:31:09',1,NULL,NULL,NULL),(139,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:11','2017-01-23 10:31:11',1,NULL,NULL,NULL),(140,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:12','2017-01-23 10:31:12',1,NULL,NULL,NULL),(141,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:12','2017-01-23 10:31:12',1,NULL,NULL,NULL),(142,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:12','2017-01-23 10:31:12',1,NULL,NULL,NULL),(143,1,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:31:13','2017-01-23 10:31:13',1,NULL,NULL,NULL),(144,66,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:34:03','2017-01-23 10:34:03',1,NULL,NULL,NULL),(145,98,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:34:47','2017-01-23 10:34:47',1,NULL,NULL,NULL),(146,99,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:35:20','2017-01-23 10:35:20',1,NULL,NULL,NULL),(147,100,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:36:20','2017-01-23 10:36:20',1,NULL,NULL,NULL),(148,101,NULL,4,NULL,3,NULL,NULL,'2017-01-23 10:36:54','2017-01-23 10:36:54',1,NULL,NULL,NULL),(149,102,NULL,4,NULL,3,'1969-12-31','1969-12-31','2017-01-23 10:37:21','2017-01-23 10:49:13',1,NULL,NULL,NULL),(150,26,NULL,4,NULL,3,NULL,NULL,'2017-01-23 10:37:51','2017-01-23 10:37:51',1,NULL,NULL,NULL),(151,104,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:40:59','2017-01-23 10:40:59',1,NULL,NULL,NULL),(152,105,NULL,4,NULL,4,NULL,NULL,'2017-01-23 10:41:23','2017-01-23 10:41:23',1,NULL,NULL,NULL),(153,15,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-23 10:54:26','2017-01-24 12:03:29',1,NULL,NULL,'IT 263'),(154,16,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-23 10:56:25','2017-01-24 12:04:02',1,NULL,NULL,'TDC 363'),(155,71,NULL,6,NULL,4,NULL,NULL,'2017-01-23 10:57:15','2017-01-23 10:57:15',1,NULL,NULL,NULL),(156,73,NULL,6,NULL,4,'1969-12-31','1969-12-31','2017-01-23 10:58:03','2017-01-24 12:04:16',1,NULL,NULL,'TDC 362'),(157,106,NULL,6,NULL,4,NULL,NULL,'2017-01-23 10:58:35','2017-01-23 10:58:35',1,NULL,NULL,NULL),(158,107,NULL,6,NULL,4,NULL,NULL,'2017-01-23 10:59:07','2017-01-23 10:59:07',1,NULL,NULL,NULL),(159,108,NULL,6,NULL,4,NULL,NULL,'2017-01-23 10:59:47','2017-01-23 10:59:47',1,NULL,NULL,NULL),(160,109,NULL,6,NULL,4,NULL,NULL,'2017-01-23 11:00:31','2017-01-23 11:00:31',1,NULL,NULL,NULL),(161,110,NULL,6,NULL,4,NULL,NULL,'2017-01-23 11:01:22','2017-01-23 11:01:22',1,NULL,NULL,NULL),(162,111,NULL,6,NULL,4,NULL,NULL,'2017-01-23 11:02:05','2017-01-23 11:02:05',1,NULL,NULL,NULL),(163,74,NULL,5,NULL,4,'1969-12-31','1969-12-31','2017-01-23 11:16:19','2017-01-24 12:05:11',1,NULL,NULL,'TDC 365'),(164,112,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:19:05','2017-01-23 11:19:05',1,NULL,NULL,NULL),(165,113,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:19:37','2017-01-23 11:19:37',1,NULL,NULL,NULL),(166,114,NULL,5,NULL,4,'1969-12-31','1969-12-31','2017-01-23 11:20:20','2017-01-24 13:06:19',1,NULL,NULL,'IT 263'),(167,115,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:24:34','2017-01-23 11:24:34',1,NULL,NULL,NULL),(168,116,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:25:17','2017-01-23 11:25:17',1,NULL,NULL,NULL),(169,117,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:25:48','2017-01-23 11:25:48',1,NULL,NULL,NULL),(170,118,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:26:22','2017-01-23 11:26:22',1,NULL,NULL,NULL),(171,119,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:27:01','2017-01-23 11:27:01',1,NULL,NULL,NULL),(172,120,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:27:38','2017-01-23 11:27:38',1,NULL,NULL,NULL),(173,120,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:27:52','2017-01-23 11:27:52',1,NULL,NULL,NULL),(174,121,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:28:38','2017-01-23 11:28:38',1,NULL,NULL,NULL),(175,122,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:30:08','2017-01-23 11:30:08',1,NULL,NULL,NULL),(176,123,NULL,5,NULL,4,NULL,NULL,'2017-01-23 11:33:15','2017-01-23 11:33:15',1,NULL,NULL,NULL),(177,88,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-23 15:50:39','2017-01-24 13:09:57',1,NULL,NULL,'CSC 242'),(178,53,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-23 15:52:29','2017-01-24 13:10:38',1,NULL,NULL,'CSC 301 & MAT140 & MAT141'),(179,12,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-23 15:53:33','2017-01-24 13:12:05',1,NULL,NULL,'CSC 300 & MAT 140'),(181,100,NULL,3,NULL,4,NULL,NULL,'2017-01-23 15:54:05','2017-01-23 15:54:05',1,NULL,NULL,NULL),(182,101,NULL,3,NULL,3,NULL,NULL,'2017-01-23 16:05:45','2017-01-23 16:05:45',1,NULL,NULL,NULL),(183,124,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:08:10','2017-01-23 16:21:48',1,NULL,NULL,NULL),(184,125,NULL,3,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:09:00','2017-01-24 13:12:52',1,NULL,NULL,'MAT 150'),(185,102,NULL,3,NULL,3,NULL,NULL,'2017-01-23 16:10:07','2017-01-23 16:10:07',1,NULL,NULL,NULL),(186,26,NULL,3,NULL,3,NULL,NULL,'2017-01-23 16:10:33','2017-01-23 16:10:33',1,NULL,NULL,NULL),(187,89,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:32:33','2017-01-24 13:13:34',1,NULL,NULL,'CSC 301'),(188,90,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:44:47','2017-01-24 13:14:16',1,NULL,NULL,'CSC 301 & CSC 374'),(189,92,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:45:29','2017-01-24 13:14:42',1,NULL,NULL,'CSC 373 & CSC 374'),(190,91,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:47:11','2017-01-24 13:15:09',1,NULL,NULL,'CSC 301'),(191,127,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:48:08','2017-01-24 13:15:38',1,NULL,NULL,'CSC 301'),(192,14,NULL,11,NULL,4,NULL,NULL,'2017-01-23 16:48:50','2017-01-23 16:48:50',1,NULL,NULL,NULL),(193,128,NULL,11,NULL,4,'1969-12-31','1969-12-31','2017-01-23 16:49:26','2017-01-24 13:16:05',1,NULL,NULL,'CSC 301 & CSC 374'),(194,28,NULL,11,NULL,4,NULL,NULL,'2017-01-23 16:58:01','2017-01-23 16:58:01',1,NULL,NULL,NULL),(195,129,NULL,11,NULL,4,NULL,NULL,'2017-01-23 17:00:03','2017-01-23 17:00:03',1,NULL,NULL,NULL),(196,108,NULL,11,NULL,4,NULL,NULL,'2017-01-23 17:01:04','2017-01-23 17:01:04',1,NULL,NULL,NULL),(197,107,NULL,11,NULL,4,NULL,NULL,'2017-01-23 17:01:51','2017-01-23 17:01:51',1,NULL,NULL,NULL),(198,112,NULL,11,NULL,4,NULL,NULL,'2017-01-23 17:02:27','2017-01-23 17:02:27',1,NULL,NULL,NULL),(199,130,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:17:46','2017-01-24 13:16:42',1,NULL,NULL,'CSC 301'),(200,131,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:18:22','2017-01-24 13:16:59',1,NULL,NULL,'CSC 374'),(201,132,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:18:50','2017-01-24 13:17:18',1,NULL,NULL,'CSC 301'),(202,133,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:19:25','2017-01-24 13:17:37',1,NULL,NULL,'SE 350'),(203,134,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:20:27','2017-01-24 13:18:00',1,NULL,NULL,'CSC 301'),(204,4,NULL,12,NULL,4,NULL,NULL,'2017-01-23 17:24:32','2017-01-23 17:24:32',1,NULL,NULL,NULL),(205,15,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:25:27','2017-01-24 13:18:36',1,NULL,NULL,'IT 263'),(206,16,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:26:53','2017-01-24 13:19:06',1,NULL,NULL,'TDC 363'),(207,135,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:27:29','2017-01-24 13:19:30',1,NULL,NULL,'CSC 242'),(208,136,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:27:54','2017-01-24 13:30:48',1,NULL,NULL,'CSC 241'),(209,45,NULL,12,NULL,4,NULL,NULL,'2017-01-23 17:28:44','2017-01-23 17:28:44',1,NULL,NULL,NULL),(210,137,NULL,12,NULL,4,NULL,NULL,'2017-01-23 17:31:53','2017-01-23 17:31:53',1,NULL,NULL,NULL),(211,25,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:33:27','2017-01-24 13:31:18',1,NULL,NULL,'MAT 140'),(212,27,NULL,12,NULL,4,NULL,NULL,'2017-01-23 17:33:57','2017-01-23 17:33:57',1,NULL,NULL,NULL),(213,113,NULL,12,NULL,3,'1969-12-31','1969-12-31','2017-01-23 17:34:36','2017-01-23 17:35:14',1,NULL,NULL,NULL),(214,93,NULL,12,NULL,4,'1969-12-31','1969-12-31','2017-01-23 17:46:31','2017-01-24 13:16:24',1,NULL,NULL,'CSC 301'),(215,138,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:52:31','2017-01-24 07:52:31',1,NULL,NULL,'IT 130'),(216,35,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:53:57','2017-01-24 07:53:57',1,NULL,NULL,'IT 211'),(217,98,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:54:33','2017-01-24 07:54:33',1,NULL,NULL,NULL),(218,99,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:55:06','2017-01-24 07:55:06',1,NULL,NULL,NULL),(219,100,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:55:46','2017-01-24 07:55:46',1,NULL,NULL,NULL),(220,101,NULL,2,NULL,3,'1969-12-31','1969-12-31','2017-01-24 07:57:23','2017-01-24 08:05:15',1,NULL,NULL,NULL),(221,102,NULL,2,NULL,3,'1969-12-31','1969-12-31','2017-01-24 07:58:36','2017-01-24 08:05:28',1,NULL,NULL,NULL),(222,26,NULL,2,NULL,3,'1969-12-31','1969-12-31','2017-01-24 07:59:08','2017-01-24 08:07:38',1,NULL,NULL,NULL),(223,104,NULL,2,NULL,4,NULL,NULL,'2017-01-24 07:59:44','2017-01-24 07:59:44',1,NULL,NULL,NULL),(224,105,NULL,2,NULL,4,NULL,NULL,'2017-01-24 08:00:12','2017-01-24 08:00:12',1,NULL,NULL,NULL),(225,139,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:08:46','2017-01-24 08:08:46',1,NULL,NULL,'IT 130'),(226,14,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:12:17','2017-01-24 08:12:17',1,NULL,NULL,NULL),(227,44,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:13:09','2017-01-24 08:13:09',1,NULL,NULL,'IT 313'),(228,28,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:14:28','2017-01-24 08:14:28',1,NULL,NULL,NULL),(230,107,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:16:00','2017-01-24 08:16:00',1,NULL,NULL,NULL),(231,108,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:16:55','2017-01-24 08:16:55',1,NULL,NULL,NULL),(232,112,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:17:35','2017-01-24 08:17:35',1,NULL,NULL,NULL),(233,112,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:17:36','2017-01-24 08:17:36',1,NULL,NULL,NULL),(234,113,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:17:59','2017-01-24 08:17:59',1,NULL,NULL,NULL),(235,140,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:18:30','2017-01-24 08:18:30',1,NULL,NULL,NULL),(236,37,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:19:05','2017-01-24 08:19:05',1,NULL,NULL,NULL),(237,37,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:19:06','2017-01-24 08:19:06',1,NULL,NULL,NULL),(238,7,NULL,10,NULL,4,NULL,NULL,'2017-01-24 08:29:59','2017-01-24 08:29:59',1,NULL,NULL,'MAT 130'),(239,142,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:36:19','2017-01-24 08:36:19',1,NULL,NULL,'IT 232'),(240,143,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:37:39','2017-01-24 08:37:39',1,NULL,NULL,'IT 130'),(241,49,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:38:33','2017-01-24 08:38:33',1,NULL,NULL,'IT 320'),(242,50,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:39:19','2017-01-24 08:39:19',1,NULL,NULL,'IT 320'),(243,4,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:40:21','2017-01-24 08:40:21',1,NULL,NULL,NULL),(244,15,NULL,7,NULL,4,'1969-12-31','1969-12-31','2017-01-24 08:41:11','2017-01-24 08:43:06',1,NULL,NULL,'IT 263'),(245,16,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:42:23','2017-01-24 08:42:23',1,NULL,NULL,'TDC 363'),(246,19,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:45:15','2017-01-24 08:45:15',1,NULL,NULL,'TDC 365'),(247,25,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:46:09','2017-01-24 08:46:09',1,NULL,NULL,'MAT 140'),(248,98,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:46:57','2017-01-24 08:46:57',1,NULL,NULL,NULL),(249,99,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:47:40','2017-01-24 08:47:40',1,NULL,NULL,NULL),(250,116,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:48:36','2017-01-24 08:48:36',1,NULL,NULL,NULL),(251,117,NULL,7,NULL,4,NULL,NULL,'2017-01-24 08:49:08','2017-01-24 08:49:08',1,NULL,NULL,NULL),(252,52,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:32:36','2017-01-24 09:32:36',1,NULL,NULL,'MAT 140'),(253,11,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:33:57','2017-01-24 09:33:57',1,NULL,NULL,'CSC 300'),(254,100,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:34:28','2017-01-24 09:34:28',1,NULL,NULL,NULL),(255,101,NULL,1,NULL,3,NULL,NULL,'2017-01-24 09:34:55','2017-01-24 09:34:55',1,NULL,NULL,NULL),(256,98,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:35:44','2017-01-24 09:35:44',1,NULL,NULL,NULL),(257,99,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:36:13','2017-01-24 09:36:13',1,NULL,NULL,NULL),(258,102,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:36:40','2017-01-24 09:36:40',1,NULL,NULL,NULL),(259,26,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:37:30','2017-01-24 09:37:30',1,NULL,NULL,NULL),(260,26,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:37:30','2017-01-24 09:37:30',1,NULL,NULL,NULL),(261,104,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:37:57','2017-01-24 09:37:57',1,NULL,NULL,NULL),(262,105,NULL,1,NULL,4,NULL,NULL,'2017-01-24 09:38:24','2017-01-24 09:38:24',1,NULL,NULL,NULL),(263,15,NULL,9,NULL,4,NULL,NULL,'2017-01-24 10:54:53','2017-01-24 10:54:53',1,NULL,NULL,'IT 263'),(264,16,NULL,9,NULL,4,NULL,NULL,'2017-01-24 10:55:57','2017-01-24 10:55:57',1,NULL,NULL,'TDC 363'),(265,19,NULL,9,NULL,4,NULL,NULL,'2017-01-24 10:58:12','2017-01-24 10:58:12',1,NULL,NULL,'TDC 365'),(266,22,NULL,9,NULL,4,NULL,NULL,'2017-01-24 10:59:07','2017-01-24 10:59:07',1,NULL,NULL,'CSC 374'),(267,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(268,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(269,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(270,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(271,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(272,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:57','2017-01-24 11:02:57',1,NULL,NULL,NULL),(273,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:02:58','2017-01-24 11:02:58',1,NULL,NULL,NULL),(274,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:03:00','2017-01-24 11:03:00',1,NULL,NULL,NULL),(275,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:03:00','2017-01-24 11:03:00',1,NULL,NULL,NULL),(276,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:03:00','2017-01-24 11:03:00',1,NULL,NULL,NULL),(277,28,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:03:09','2017-01-24 11:03:09',1,NULL,NULL,NULL),(278,21,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:03:40','2017-01-24 11:03:40',1,NULL,NULL,'CNS 378  ou CSC 374'),(279,144,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:04:22','2017-01-24 11:04:22',1,NULL,NULL,'CSC 374  ou TDC 377'),(280,108,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:07:21','2017-01-24 11:07:21',1,NULL,NULL,NULL),(281,108,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:07:22','2017-01-24 11:07:22',1,NULL,NULL,NULL),(282,107,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:08:35','2017-01-24 11:08:35',1,NULL,NULL,NULL),(283,112,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:09:09','2017-01-24 11:09:09',1,NULL,NULL,NULL),(284,113,NULL,9,NULL,4,NULL,NULL,'2017-01-24 11:09:37','2017-01-24 11:09:37',1,NULL,NULL,NULL),(287,25,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:22:56','2017-01-24 11:22:56',1,NULL,NULL,'MAT 140'),(288,30,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:27:09','2017-01-24 11:27:09',1,NULL,NULL,'CNS 394'),(289,145,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:28:01','2017-01-24 11:28:01',1,NULL,NULL,NULL),(290,145,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:28:02','2017-01-24 11:28:02',1,NULL,NULL,NULL),(291,146,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:28:50','2017-01-24 11:28:50',1,NULL,NULL,'CNS 378  ou CSC 374'),(292,137,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:29:32','2017-01-24 11:29:32',1,NULL,NULL,NULL),(293,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:08','2017-01-24 11:31:08',1,NULL,NULL,NULL),(294,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:09','2017-01-24 11:31:09',1,NULL,NULL,NULL),(295,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:09','2017-01-24 11:31:09',1,NULL,NULL,NULL),(296,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:10','2017-01-24 11:31:10',1,NULL,NULL,NULL),(297,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:10','2017-01-24 11:31:10',1,NULL,NULL,NULL),(298,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:11','2017-01-24 11:31:11',1,NULL,NULL,NULL),(299,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:11','2017-01-24 11:31:11',1,NULL,NULL,NULL),(300,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:15','2017-01-24 11:31:15',1,NULL,NULL,NULL),(301,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:15','2017-01-24 11:31:15',1,NULL,NULL,NULL),(302,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:16','2017-01-24 11:31:16',1,NULL,NULL,NULL),(303,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:16','2017-01-24 11:31:16',1,NULL,NULL,NULL),(304,109,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:16','2017-01-24 11:31:16',1,NULL,NULL,NULL),(305,110,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:31:49','2017-01-24 11:31:49',1,NULL,NULL,NULL),(306,111,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:32:38','2017-01-24 11:32:38',1,NULL,NULL,NULL),(307,116,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:34:26','2017-01-24 11:34:26',1,NULL,NULL,NULL),(308,117,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:35:09','2017-01-24 11:35:09',1,NULL,NULL,NULL),(309,121,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:35:58','2017-01-24 11:35:58',1,NULL,NULL,NULL),(310,147,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:40:10','2017-01-24 11:40:10',1,NULL,NULL,NULL),(311,148,NULL,8,NULL,4,NULL,NULL,'2017-01-24 11:40:34','2017-01-24 11:40:34',1,NULL,NULL,NULL),(312,57,NULL,10,NULL,20,NULL,NULL,'2017-03-24 18:16:36','2017-03-24 18:16:36',1,NULL,NULL,NULL);
/*!40000 ALTER TABLE `COURSE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COURSE_HISTORY`
--

DROP TABLE IF EXISTS `COURSE_HISTORY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COURSE_HISTORY` (
  `COURSE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `CLASS_ID` mediumint(9) NOT NULL,
  `TEACHER_ID` bigint(20) NOT NULL,
  `MAX_MARK` double NOT NULL,
  `BEGIN_DATE` date NOT NULL,
  `END_DATE` date DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`COURSE_ID`),
  UNIQUE KEY `IX_COURSE_HISTORY_1` (`TEACHER_ID`,`SUBJECT_ID`,`CLASS_ID`,`BEGIN_DATE`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COURSE_HISTORY`
--

LOCK TABLES `COURSE_HISTORY` WRITE;
/*!40000 ALTER TABLE `COURSE_HISTORY` DISABLE KEYS */;
/*!40000 ALTER TABLE `COURSE_HISTORY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COURSE_PAYMENT`
--

DROP TABLE IF EXISTS `COURSE_PAYMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COURSE_PAYMENT` (
  `COURSE_PAYMENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_COURSE_ID` bigint(20) NOT NULL,
  `PAYMENT_DATE` date DEFAULT NULL,
  `AMOUNT` double DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`COURSE_PAYMENT_ID`),
  KEY `STUDENT_COURSE_ID` (`STUDENT_COURSE_ID`),
  CONSTRAINT `FK_COURSE_PAYMENT_1` FOREIGN KEY (`STUDENT_COURSE_ID`) REFERENCES `STUDENT_COURSE` (`STUDENT_COURSE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COURSE_PAYMENT`
--

LOCK TABLES `COURSE_PAYMENT` WRITE;
/*!40000 ALTER TABLE `COURSE_PAYMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `COURSE_PAYMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `COURSE_REGISTRATION`
--

DROP TABLE IF EXISTS `COURSE_REGISTRATION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `COURSE_REGISTRATION` (
  `COURSE_REGISTRATION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `USER_ID` bigint(20) DEFAULT NULL,
  `COURSE_ID` mediumint(9) DEFAULT NULL,
  `COMMENTS` text,
  `STATUS` tinyint(4) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`COURSE_REGISTRATION_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COURSE_REGISTRATION`
--

LOCK TABLES `COURSE_REGISTRATION` WRITE;
/*!40000 ALTER TABLE `COURSE_REGISTRATION` DISABLE KEYS */;
/*!40000 ALTER TABLE `COURSE_REGISTRATION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CURRICULUM`
--

DROP TABLE IF EXISTS `CURRICULUM`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CURRICULUM` (
  `CURRICULUM_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `WEEK_NBR` mediumint(9) DEFAULT NULL,
  `WEEK_START_DATE` date DEFAULT NULL,
  `OBJECTIVE` text NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`CURRICULUM_ID`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_CURRICULUM_1` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_CURRICULUM_2` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`),
  CONSTRAINT `FK_CURRICULUM_3` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CURRICULUM`
--

LOCK TABLES `CURRICULUM` WRITE;
/*!40000 ALTER TABLE `CURRICULUM` DISABLE KEYS */;
/*!40000 ALTER TABLE `CURRICULUM` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `CURRICULUM_PROGRESS`
--

DROP TABLE IF EXISTS `CURRICULUM_PROGRESS`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `CURRICULUM_PROGRESS` (
  `PROGRESS_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `CLASS_ID` mediumint(9) NOT NULL,
  `TEACHER_ID` bigint(20) NOT NULL,
  `STATUS` tinyint(4) DEFAULT NULL,
  `COMMENT` text,
  `CURRICULUM_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`PROGRESS_ID`),
  KEY `CLASS_ID` (`CLASS_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  KEY `CURRICULUM_ID` (`CURRICULUM_ID`),
  CONSTRAINT `FK_CURRICULUM_PROGRESS_1` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_CURRICULUM_PROGRESS_2` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`),
  CONSTRAINT `FK_CURRICULUM_PROGRESS_3` FOREIGN KEY (`CURRICULUM_ID`) REFERENCES `CURRICULUM` (`CURRICULUM_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `CURRICULUM_PROGRESS`
--

LOCK TABLES `CURRICULUM_PROGRESS` WRITE;
/*!40000 ALTER TABLE `CURRICULUM_PROGRESS` DISABLE KEYS */;
/*!40000 ALTER TABLE `CURRICULUM_PROGRESS` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `DISEASE`
--

DROP TABLE IF EXISTS `DISEASE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `DISEASE` (
  `DISEASE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`DISEASE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `DISEASE`
--

LOCK TABLES `DISEASE` WRITE;
/*!40000 ALTER TABLE `DISEASE` DISABLE KEYS */;
/*!40000 ALTER TABLE `DISEASE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EVENT`
--

DROP TABLE IF EXISTS `EVENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EVENT` (
  `EVENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(100) NOT NULL,
  `BEGIN_TIME` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'FORMAT HH24:MI (14:50)',
  `END_TIME` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00' COMMENT 'FORMAT HH24:MI (14:50)',
  `DESCRIPTION` text,
  `STATUS` tinyint(4) DEFAULT NULL,
  `ADDRESS` text NOT NULL,
  `CITY` varchar(250) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`EVENT_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EVENT`
--

LOCK TABLES `EVENT` WRITE;
/*!40000 ALTER TABLE `EVENT` DISABLE KEYS */;
INSERT INTO `EVENT` VALUES (4,'DG IPNET, invité de la TVT, Emission IDEES','2016-12-04 21:00:00','2016-12-04 22:00:00',NULL,1,'TVT, TELEVISION TOGOLAISE','LOME','2017-01-08 16:44:04','2017-01-08 23:18:17',1),(5,'DP IPNET, invité du Journal du Dimanche','2016-12-04 13:00:00','2016-12-04 14:00:00',NULL,1,'TVT, TELEVISION TOGOLAISE','Lome','2017-01-08 16:44:57','2017-01-08 23:17:41',1),(6,'Séminaire à AGORA SENGHOR','2016-11-19 08:00:00','2016-11-19 12:00:00',NULL,1,'AGORA SENGHOR','Lome','2017-01-08 16:45:54','2017-01-08 23:18:50',1),(7,'Présentation au Collège NDE','2017-01-10 10:00:00','2017-01-10 12:00:00',NULL,1,'Collège NDE','Lome','2017-01-08 16:46:38','2017-01-08 23:17:06',1);
/*!40000 ALTER TABLE `EVENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EVENT_TYPE`
--

DROP TABLE IF EXISTS `EVENT_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EVENT_TYPE` (
  `EVENT_TYPE_ID` tinyint(4) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `SHOW_ON_GRADE_REPORT` char(1) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`EVENT_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EVENT_TYPE`
--

LOCK TABLES `EVENT_TYPE` WRITE;
/*!40000 ALTER TABLE `EVENT_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `EVENT_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EXAM`
--

DROP TABLE IF EXISTS `EXAM`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EXAM` (
  `EXAM_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `EXAM_DATE` date DEFAULT NULL,
  `EXAM_TYPE_ID` mediumint(9) NOT NULL,
  `EVALUATION_TYPE` tinyint(4) NOT NULL DEFAULT '0' COMMENT '0 - NOTE DE CLASSE, 1 - EXAMEN (COMPOSITION)',
  `PUBLISH_MARKS` tinyint(4) NOT NULL DEFAULT '0' COMMENT '1= YES, 0=NO',
  `COURSE_ID` mediumint(9) NOT NULL,
  `TERM_ID` mediumint(9) NOT NULL,
  `MAX_MARK` double NOT NULL,
  `RATIO` double NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`EXAM_ID`),
  KEY `EXAM_TYPE_ID` (`EXAM_TYPE_ID`),
  KEY `TERM_ID` (`TERM_ID`),
  KEY `COURSE_ID` (`COURSE_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_EXAM_1` FOREIGN KEY (`EXAM_TYPE_ID`) REFERENCES `EXAM_TYPE` (`EXAM_TYPE_ID`),
  CONSTRAINT `FK_EXAM_2` FOREIGN KEY (`TERM_ID`) REFERENCES `TERM` (`TERM_ID`),
  CONSTRAINT `FK_EXAM_4` FOREIGN KEY (`COURSE_ID`) REFERENCES `COURSE` (`COURSE_ID`),
  CONSTRAINT `FK_EXAM_5` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EXAM`
--

LOCK TABLES `EXAM` WRITE;
/*!40000 ALTER TABLE `EXAM` DISABLE KEYS */;
/*!40000 ALTER TABLE `EXAM` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EXAMPTION`
--

DROP TABLE IF EXISTS `EXAMPTION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EXAMPTION` (
  `EXAMPTION_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `EXPT_REASON_ID` smallint(6) NOT NULL,
  `COMMENTS` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `COURSE_ID` mediumint(9) NOT NULL,
  `STUDENT_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`EXAMPTION_ID`),
  KEY `COURSE_ID` (`COURSE_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  CONSTRAINT `FK_EXAMPTION_1` FOREIGN KEY (`COURSE_ID`) REFERENCES `COURSE` (`COURSE_ID`),
  CONSTRAINT `FK_EXAMPTION_2` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EXAMPTION`
--

LOCK TABLES `EXAMPTION` WRITE;
/*!40000 ALTER TABLE `EXAMPTION` DISABLE KEYS */;
/*!40000 ALTER TABLE `EXAMPTION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EXAM_TIMETABLE`
--

DROP TABLE IF EXISTS `EXAM_TIMETABLE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EXAM_TIMETABLE` (
  `TIMETABLE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `EXAM_DATE` date NOT NULL,
  `BEGIN_TIME` varchar(5) NOT NULL,
  `END_TIME` varchar(5) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TERM_ID` mediumint(9) DEFAULT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `CLASS_ID` mediumint(9) NOT NULL,
  `COURSE_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`TIMETABLE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EXAM_TIMETABLE`
--

LOCK TABLES `EXAM_TIMETABLE` WRITE;
/*!40000 ALTER TABLE `EXAM_TIMETABLE` DISABLE KEYS */;
/*!40000 ALTER TABLE `EXAM_TIMETABLE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EXAM_TYPE`
--

DROP TABLE IF EXISTS `EXAM_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `EXAM_TYPE` (
  `EXAM_TYPE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`EXAM_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EXAM_TYPE`
--

LOCK TABLES `EXAM_TYPE` WRITE;
/*!40000 ALTER TABLE `EXAM_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `EXAM_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `FAQ`
--

DROP TABLE IF EXISTS `FAQ`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `FAQ` (
  `FAQ_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(200) DEFAULT NULL,
  `MESSAGE` text NOT NULL,
  `STATUS` tinyint(4) DEFAULT '1',
  `RANK` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`FAQ_ID`)
) ENGINE=MyISAM AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `FAQ`
--

LOCK TABLES `FAQ` WRITE;
/*!40000 ALTER TABLE `FAQ` DISABLE KEYS */;
INSERT INTO `FAQ` VALUES (2,'Quelles sont les opportunités de stage pour les étudiants ?','<p class=\"ql-align-justify\">Il existe plusieurs options de stage pour les étudiants de IPNET INSTITUTE OF TECHNOLOGY&nbsp;:</p><ul><li class=\"ql-align-justify\">Les plus brillants de nos étudiants seront admis en stage, sur les projets clients, à IPNET EXPERTS SA, cabinet informatique, deuxième filiale du Groupe IPNET, dont la mission est l’informatisation des entreprises (Intégration de solutions, études de projets, audit &amp; consulting, support technique, formations professionnelles)&nbsp;;</li><li class=\"ql-align-justify\">IPNET EXPERTS SA offre aussi des stages sur des projets internes à l’entreprise&nbsp;;</li><li class=\"ql-align-justify\">Stages dans les entreprises au Togo&nbsp;: IPNET a développé, au fil des ans, une réelle réputation d’expertise dans le domaine des formations&nbsp;; de ce fait, nos étudiants demandeurs de stage en entreprise ont plus de chance de se faire accepter&nbsp;;</li><li class=\"ql-align-justify\">A la fin de la première année, nous conseillons plutôt à nos étudiants de se consacrer sur la préparation de leur certifications professionnelles en s’entrainant à IPNET, dans les Labs dédiés à cet effet et y travailler sur des projets spécifiquement conçus pour les aider à développer des compétences pratiques en informatique.&nbsp;L’objectif de cette démarche est de permettre à nos étudiants d’être titulaires si possible de deux certifications professionnelles à l’issue de la deuxième année d’études, ce qui augmenterait&nbsp;&nbsp;énormément leur chance d’obtenir un stage en entreprise après la deuxième année.</li></ul>',1,2,'2017-03-19 18:03:06','2017-03-19 18:04:23',1),(3,'Le programme d’enseignement à IPNET INSTITUTE OF TECHNOLOGY permet-il de passer les certifications professionnelles ?','<p>Oui, c’est ce qui fait la vraie spécificité de nos programmes d’enseignement&nbsp;:</p><ul><li>L’étudiant suit, chaque année, un cours de certification professionnelle&nbsp;;</li><li>Au cours de l’année, pendant les congés et vacances, les Labs d’entrainement pour étudiants sont ouverts pour leur permettre d’accélérer la préparation des certifications. Nous avons des instructeurs de Travaux Pratiques pour assister les étudiants dans leurs travaux.</li></ul>',1,3,'2017-03-19 18:10:02','2017-03-19 18:10:02',1),(4,'Je veux étudier en informatique mais je me demande quelle est la meilleure branche ? ','<p><strong>&nbsp;</strong>Cela dépend de l’option de carrière que vous souhaitez entreprendre en informatique. Pour vous aider à faire le meilleur choix, nous avons écrit deux documents que vous pouvez téléchargement&nbsp;:</p><ul><li>1<sup>er</sup> document (résumé succinct)&nbsp;:&nbsp;<a href=\"http://www.ipnetuniversity.com/docs/PosterInformatique.pdf \" target=\"_blank\" style=\"color: windowtext;\">http://www.ipnetuniversity.com/docs/PosterInformatique.pdf</a><a href=\"http://www.ipnetuniversity.com/docs/PosterInformatique.pdf \" target=\"_blank\">&nbsp;</a></li><li>2<sup>eme</sup> document (plus détaillé)&nbsp;:&nbsp;http://<a href=\"https://l.facebook.com/l.php?u=http%3A%2F%2Fwww.ipnetuniversity.com%2Finformatique.pdf&amp;h=ATMLg_ta0M5iEJLCXWjmXp4wMk6rtjHguEUeJgfHrI5ld3rWfAv7OYbOQUr57N-7yeQQyxIUuQiyQa01GjP2plyXy5X5_qIppUDURBRJhp3Dd2R2Gugq4ZIMezwhtRhPIkDzCXk\" target=\"_blank\" style=\"color: windowtext;\">www.ipnetuniversity.com/informatique.pdf</a></li></ul><p>Pour résumer&nbsp;:</p><p><strong style=\"background-color: white; color: rgb(192, 0, 0);\">1.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Il existe trois options de carrière en informatique</strong><span style=\"background-color: white; color: rgb(192, 0, 0);\"> :</span></p><ul><li><strong><u>OPTION 1</u></strong>&nbsp;: se qualifier pour chercher un poste d’informaticien dans les entreprises publiques ou privées ;</li><li><strong><u>OPTION 2</u></strong> : se qualifier pour créer ou travailler dans les startups&nbsp;en vue de créer et vendre des solutions ;</li><li><strong><u>OPTION 3</u></strong>&nbsp;: se qualifier pour aller compétir en Europe, en Amérique du Nord, ou dans les parcs technologiques en cours de création en Afrique (Konza Technology City au Kenya, Hope City au Ghana, etc.) ;</li></ul><p><strong style=\"background-color: white; color: rgb(192, 0, 0);\">2.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Notre Conseil </strong></p><ul><li><strong><u>OPTION 1</u></strong>&nbsp;: c’est plus rentable d’étudier dans les branches 2 à 5, puis se lancer dans les formations professionnelles en vue de passer les certifications ;</li><li><strong><u>OPTION 2</u></strong>&nbsp;: les meilleures branches sont 5 et 7&nbsp;;</li><li><strong><u>OPTION 3</u></strong>&nbsp;: les meilleures branches sont de 5 à 9, ou n’importe quelle branche mais passer les certifications jusqu’au niveau Expert&nbsp;;</li></ul><p><strong style=\"background-color: white; color: rgb(192, 0, 0);\">3.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Le lien entre les branches et avec les Mathématiques</strong></p><p>Plus le numéro de la branche croit, plus il faut être fort en Maths&nbsp;;</p><ul><li>Lorsqu’on étudie dans une branche au numéro N donné (voir ci-contre), on peut faire carrière dans la branche elle-même ainsi que dans les branches aux numéros inférieurs, mais c’est plus difficile de faire carrière dans les branches aux numéros supérieurs&nbsp;;</li><li>Lorsqu’on étudie les branches 2 à 5, c’est plus rentable de s’arrêter à la Licence et de mettre tous ses moyens dans les formations en vue de passer les certifications professionnelles, pour être plus compétitif au plan international&nbsp;:</li><li class=\"ql-indent-1\">Les certifications sont organisées en filières (sécurité informatique, réseaux &amp; systèmes, etc.) et en 4 niveaux hiérarchiques (débutant, intermédiaire, avancée et expert)&nbsp;;</li><li class=\"ql-indent-1\">Après une licence, cela prend 2 à trois ans, en formation intensive dans un centre de formation spécialisé comme IPNET, pour passer du niveau <strong style=\"color: rgb(192, 0, 0);\">Débutant</strong> jusqu’au niveau <strong style=\"color: rgb(192, 0, 0);\">Expert</strong>.</li><li class=\"ql-indent-1\">Lorsqu’on étudie dans les branches 6 à 9, il est recommandé de faire au minimum un Master pour être plus compétitif au plan international</li></ul>',1,4,'2017-03-19 18:12:22','2017-03-22 06:16:37',1),(5,'Les étudiants disposeront-ils de logement sur le campus ?','<p class=\"ql-align-justify\">Oui, la construction de l’immeuble de la résidence des étudiants sera achevée au plus tard en Janvier 2018. Il se trouve non loin de l’immeuble abritant les salles de cours. Il y aura des studios ainsi que des appartements de deux chambres salon pour les étudiants qui souhaitent vivre regroupés.</p><p class=\"ql-align-justify\">En attendant cette échéance, il existe des options de logement abordable (un studio propre de 20 a 30 000 f cfa le mois) dans le quartier abritant notre campus et ses environs. Pour plus d’information, prière contacter notre service Logistique (+228 99 31 07 15)</p>',1,5,'2017-03-21 21:07:37','2017-03-21 21:10:33',1);
/*!40000 ALTER TABLE `FAQ` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `FEEDBACK`
--

DROP TABLE IF EXISTS `FEEDBACK`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `FEEDBACK` (
  `FEEDBACK_ID` bigint(20) NOT NULL,
  `QUESTION_ID` bigint(20) NOT NULL,
  `USER_ID` bigint(20) NOT NULL,
  `REMARK` text NOT NULL,
  `REVIEWED_BY` bigint(20) DEFAULT NULL,
  `REVIEW_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `REVIEW_COMMENT` text,
  `IS_VALID` tinyint(4) DEFAULT NULL COMMENT '1= YES THE REMARK IS VALID, 0 = NO IT IS NOT',
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`FEEDBACK_ID`),
  KEY `QUESTION_ID` (`QUESTION_ID`),
  CONSTRAINT `FK_FEEDBACK_1` FOREIGN KEY (`QUESTION_ID`) REFERENCES `QUESTION` (`QUESTION_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `FEEDBACK`
--

LOCK TABLES `FEEDBACK` WRITE;
/*!40000 ALTER TABLE `FEEDBACK` DISABLE KEYS */;
/*!40000 ALTER TABLE `FEEDBACK` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `FILES`
--

DROP TABLE IF EXISTS `FILES`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `FILES` (
  `FILE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `CONTENT` longblob,
  `NAME` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `STUDENT_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`FILE_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  CONSTRAINT `FK_FILES_1` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `FILES`
--

LOCK TABLES `FILES` WRITE;
/*!40000 ALTER TABLE `FILES` DISABLE KEYS */;
/*!40000 ALTER TABLE `FILES` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `FURNITURE`
--

DROP TABLE IF EXISTS `FURNITURE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `FURNITURE` (
  `FURNITURE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `DESCRIPTION` text NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`FURNITURE_ID`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_FURNITURE_1` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`),
  CONSTRAINT `FK_FURNITURE_2` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_FURNITURE_3` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `FURNITURE`
--

LOCK TABLES `FURNITURE` WRITE;
/*!40000 ALTER TABLE `FURNITURE` DISABLE KEYS */;
/*!40000 ALTER TABLE `FURNITURE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `GRADE`
--

DROP TABLE IF EXISTS `GRADE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `GRADE` (
  `GRADE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `BEGIN_RANGE` double DEFAULT NULL,
  `END_RANGE` double DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`GRADE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `GRADE`
--

LOCK TABLES `GRADE` WRITE;
/*!40000 ALTER TABLE `GRADE` DISABLE KEYS */;
/*!40000 ALTER TABLE `GRADE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `JOB`
--

DROP TABLE IF EXISTS `JOB`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `JOB` (
  `JOB_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `DETAIL` varchar(500) DEFAULT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `MESSAGE` varchar(250) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`JOB_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `JOB`
--

LOCK TABLES `JOB` WRITE;
/*!40000 ALTER TABLE `JOB` DISABLE KEYS */;
/*!40000 ALTER TABLE `JOB` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `LEVELS`
--

DROP TABLE IF EXISTS `LEVELS`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `LEVELS` (
  `LEVEL_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `DESCRIPTION` text,
  `COLLEGE_ID` mediumint(9) DEFAULT NULL,
  `ADMISSION` text,
  `FEES` text,
  `DURATION` tinyint(4) DEFAULT NULL,
  `PIC` varchar(50) DEFAULT 'level.jpg',
  `OPEN_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`LEVEL_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `LEVELS`
--

LOCK TABLES `LEVELS` WRITE;
/*!40000 ALTER TABLE `LEVELS` DISABLE KEYS */;
INSERT INTO `LEVELS` VALUES (1,'Licence en Cyber Sécurité - 1ère année','2017-01-29 08:54:44','2017-01-27 10:10:57',1,NULL,4,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(3,'Licence en Réseaux, Systèmes & Sécurité - 3ème année','2017-01-29 08:54:44','2017-01-27 10:10:49',1,NULL,1,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(4,'Licence en Génie Logiciel - 3ème année','2017-01-29 08:54:44','2017-01-27 10:10:35',1,NULL,2,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(5,'Licence en Informatique de Gestion - 3ème année','2017-01-29 08:54:44','2017-01-27 10:10:26',1,NULL,3,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(6,'Licence en Cyber Sécurité - 3ème année','2017-01-29 08:54:44','2017-01-27 10:10:15',1,NULL,4,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(7,'Licence en Informatique de Gestion - 1ère année','2017-01-29 08:54:44','2017-01-27 10:10:05',1,NULL,3,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(8,'Licence en Génie Logiciel - 1ère année','2017-01-29 08:54:44','2017-01-27 10:09:51',1,NULL,2,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(9,'Licence en Réseaux, Systèmes & Sécurité - 1ère année','2017-01-29 08:54:44','2017-01-27 10:09:35',1,NULL,1,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(10,'Licence en Cyber Sécurité - 2ème année','2017-01-29 08:54:44','2017-01-27 10:09:25',1,NULL,4,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(11,'Licence en Informatique de Gestion - 2ème année','2017-01-29 08:54:44','2017-01-27 10:09:15',1,NULL,3,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(12,'Licence en Génie Logiciel - 2ème année','2017-01-29 08:54:44','2017-01-27 10:09:06',1,NULL,2,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44'),(13,'Licence en Réseaux, Systèmes & Sécurité - 2ème année','2017-01-29 08:54:44','2017-01-27 10:08:52',1,NULL,1,NULL,NULL,NULL,'level.jpg','2017-01-29 08:54:44');
/*!40000 ALTER TABLE `LEVELS` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `LEVEL_COLLEGE`
--

DROP TABLE IF EXISTS `LEVEL_COLLEGE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `LEVEL_COLLEGE` (
  `LEVEL_COLLEGE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `COLLEGE_ID` mediumint(9) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`LEVEL_COLLEGE_ID`),
  KEY `FK_COLLEGE_LVL_1` (`COLLEGE_ID`),
  KEY `FK_COLLEGE_LVL_2` (`LEVEL_ID`),
  CONSTRAINT `FK_COLLEGE_LVL_1` FOREIGN KEY (`COLLEGE_ID`) REFERENCES `COLLEGE` (`COLLEGE_ID`),
  CONSTRAINT `FK_COLLEGE_LVL_2` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `LEVEL_COLLEGE`
--

LOCK TABLES `LEVEL_COLLEGE` WRITE;
/*!40000 ALTER TABLE `LEVEL_COLLEGE` DISABLE KEYS */;
INSERT INTO `LEVEL_COLLEGE` VALUES (13,1,3,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(14,1,9,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(15,1,13,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(16,2,4,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(17,2,8,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(18,2,12,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(19,3,5,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(20,3,7,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(21,3,11,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(22,4,1,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(23,4,10,'2017-01-09 07:04:19','2017-01-09 07:04:19',1),(24,4,6,'2017-01-09 07:04:19','2017-01-09 07:04:19',1);
/*!40000 ALTER TABLE `LEVEL_COLLEGE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `MAIL`
--

DROP TABLE IF EXISTS `MAIL`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `MAIL` (
  `MAIL_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SUBJECT` text NOT NULL,
  `BODY` text NOT NULL,
  `STATUS` smallint(6) DEFAULT '0',
  `USER_ID` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`MAIL_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `MAIL`
--

LOCK TABLES `MAIL` WRITE;
/*!40000 ALTER TABLE `MAIL` DISABLE KEYS */;
/*!40000 ALTER TABLE `MAIL` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `MARK`
--

DROP TABLE IF EXISTS `MARK`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `MARK` (
  `MARK_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `EXAM_ID` mediumint(9) DEFAULT NULL,
  `ENROLLMENT_ID` mediumint(9) DEFAULT NULL,
  `STUDENT_COURSE_ID` bigint(20) DEFAULT NULL,
  `COMMENTS` varchar(50) DEFAULT NULL,
  `MAX_MARK` double DEFAULT NULL,
  `MARK` double NOT NULL,
  `GRADE_ID` mediumint(9) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `APPROVED_BY` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`MARK_ID`),
  KEY `EXAM_ID` (`EXAM_ID`),
  KEY `ENROLLMENT_ID` (`ENROLLMENT_ID`),
  KEY `GRADE_ID` (`GRADE_ID`),
  KEY `STUDENT_COURSE_ID` (`STUDENT_COURSE_ID`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `MARK`
--

LOCK TABLES `MARK` WRITE;
/*!40000 ALTER TABLE `MARK` DISABLE KEYS */;
/*!40000 ALTER TABLE `MARK` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `MEDICAL_VISIT`
--

DROP TABLE IF EXISTS `MEDICAL_VISIT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `MEDICAL_VISIT` (
  `MEDICAL_VISIT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `VISIT_DATE` date NOT NULL,
  `DIAGNOSIS` text,
  `PRESCRIPTION` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `USER_ID` bigint(20) NOT NULL,
  `CONSULTED_BY` varchar(100) NOT NULL,
  `DISEASE_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`MEDICAL_VISIT_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `DISEASE_ID` (`DISEASE_ID`),
  CONSTRAINT `FK_MEDICAL_VISITE_2` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`),
  CONSTRAINT `FK_MEDICAL_VISIT_2` FOREIGN KEY (`DISEASE_ID`) REFERENCES `DISEASE` (`DISEASE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `MEDICAL_VISIT`
--

LOCK TABLES `MEDICAL_VISIT` WRITE;
/*!40000 ALTER TABLE `MEDICAL_VISIT` DISABLE KEYS */;
/*!40000 ALTER TABLE `MEDICAL_VISIT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `NEWS`
--

DROP TABLE IF EXISTS `NEWS`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `NEWS` (
  `NEWS_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(100) NOT NULL,
  `NEWS_DATE` date NOT NULL,
  `MESSAGE` text NOT NULL,
  `PIC` varchar(50) DEFAULT 'news.jpg',
  `AUTHOR` varchar(100) DEFAULT NULL,
  `STATUS` tinyint(4) DEFAULT '1',
  `RANK` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`NEWS_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `NEWS`
--

LOCK TABLES `NEWS` WRITE;
/*!40000 ALTER TABLE `NEWS` DISABLE KEYS */;
INSERT INTO `NEWS` VALUES (1,'Brillant parcours de Hilda vers le CCIE R&S','2017-01-04','<p class=\"ql-align-justify\"><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">J’ai l’honneur de recevoir pour ce premier entretien sur notre blog une «&nbsp;dame de fer&nbsp;» hors du commun. Tout le plaisir est pour moi de vous offrir cet intéressant entretien avec&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda Attangueur CCIE R&amp;S N°17897</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">. Vous y apprendrez comment Hilda s’y ai pris pour concrétiser son brillant parcours jusqu’au Cisco Certified Internetwork Expert (CCIE).</span></p><p class=\"ql-align-justify\">Vous pouvez écouter le fichier MP3 directement depuis le blog ou le télécharger en suivant le lien ci-dessus.</p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\"><em>Transcription texte de l’audio</em></strong></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Bonjour, je suis avec Hilda Attangueur pour un entretien sur son brillant parcours d’ingénieur Cisco. Hilda est CCIE routing and switching N°17897. Je suis tombé dans mes lectures sur son palmarès et elle a bien voulu nous accorder cet entretien pour parler de son brillant parcours. Bonjour Hilda, pouvez-vous vous présenter un peu, votre parcours jusqu’au CCIE Cisco&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je m’appelle Braun Hilda, Ngum Attangueur, je suis camerounaise. Je suis né et j’ai grandi au Cameroun. J’ai fait après le Lycée, un an à l’école Polytechnique de Yaoundé, année après laquelle j’ai bénéficié d’une bourse Sino – Camerounaise qui m’a amené à l’université de&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\"><em>&nbsp;Jilin</em></strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">, a Changchun au&nbsp;nord-est de la Chine pour étudier l’informatique. Après une année de langue, j’ai entamé mon cursus universitaire de quatre ans pour obtenir mon bachelor. J’ai voulu parallèlement à l’université, faire des certifications afin de me préparer à la vie d’entreprise. J’avais choisi les certifications Microsoft pour commencer. Un jour je m’étais rendu à Pékin pour visiter des amis et faire du book shopping comme j’en raffolais. J’y ai alors rencontré un ami camerounais qui était venu à Pékin pour son lab Cisco. C’est lui qui m’a parlé de Cisco et ses certifications, j’avais même déjà acheté les livres pour préparer le MCSE (Microsoft Certified Systems Engineer). Il m’avait fait comprendre que les certifications Microsoft ne payent pas autant que celles de Cisco. J’ai alors acheté les bouquins Cisco également et m’y suis mis. Pendant les vacances d’été 2005, je suis descendu sur&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;Wuhan</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;où j’ai suivi des cours Cisco et passé mon CCNA avec des labs disponible aux étudiants pour la pratique. J’ai fait le tout en deux semaines puisque je me préparais déjà depuis l’université. Après ma dernière année de Bachelor, je suis allez à Guangzhou au Sud de la Chine&nbsp;pour continuer au CCNP. J’y ai alors rencontré un ghanéen qui venait pour son lab et qui m’avait beaucoup encouragé à continuer au CCIE. J’ai alors suivi ses conseils et à la fin de ma préparation du CCNP, j’ai demandé conseil à mon professeur qui m’a conseillé d’étudier encore plus pour directement passer l’examen écrit du CCIE.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai lu sur le net que vous avez décliné la bourse de l’université pour le master au profit du CCIE, dites-moi, ce choix n’a pas été difficile à faire&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Ce choix a été évident pour moi, je ne voulais vraiment pas après cinq années passées à l’université continuer avec un master sans vraiment savoir qu’est-ce que cela m’apportera à la fin. J’avais toujours eu une passion pour la programmation que je faisais déjà au lycée avant d’aller en Chine, mais je me suis rendu compte qu’à l’université, on passait trop de temps des théories monstres qui nous prennent la tête pendant des jours. Moi j’aime faire la fête et ne me vois pas tout à fait la dedans, j’ai alors décidé de me consacrer aux réseaux. J’ai vraiment aimé les cours Cisco quand j’ai commencé. C’est beaucoup moins théorique en ce sens que tu fais les manipulations et tu vois les résultats concrets. J’ai alors décidé de décliner la bourse de trois ans du master pour me consacrer aux certifications Cisco.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Le cycle professionnel routing and switching faisait combien d’examen quand vous l’aviez passé&nbsp;? C’est trois examens actuellement si je ne me trompe.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Les examens du cycle pro routing and switching étaient quatre dans le temps, mais je ne les ai pas passé séparément. J’ai étudié normalement pour la préparation des quatre et ai continué après pour passer directement le CCIE written (écrit). Mon professeur me l’avait conseillé ainsi pour économiser de l’argent puisque j’étais encore étudiant.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Cumuler ces quatre modules du CCNP jusqu’au CCIE n’a pas été difficile&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si, c’était tellement difficile. J’ai lu les deux volumes du livre IP Fondamentals du début jusqu’à la fin trois fois. Je m’occupais essentiellement à cela dans la journée et les soirs je donnais des cours de CCNA.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si je comprends bien, durant toute votre préparation du cycle pro, vous n’avez pas un travail qui vous mettait en contact avec les équipements Cisco au quotidien. Les gens disent souvent que c’est toujours plus avantageux d’être avec les équipements au quotidien.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda&nbsp;</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">: Non, pas du tout, J’avais accès à un grand labo équipé de plus de 20 routeurs, plus de 32 switchs, avec plein d’autres équipements qui appartenait à l’académie et j’avais l’accès libre. J’y étais presque tous les jours. Cela me donnait l’occasion de pratiquer tout ce que je lis.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: pensez-vous que si ce n’était pas en Chine mais au Cameroun, vous auriez eu accès à un labo pareil pour votre préparation&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Non pas du tout, quand j’étais rentré au Cameroun en 2007, j’avais un projet de mettre en place un labo, il est toujours d’actualité ce projet et j’y travaille toujours. J’ai souvent rencontré au Cameroun des gens qui sont très bien en théories, mais la pratique ne suit pas toujours. Même en utilisant les outils de simulation, ce n’est pas toujours évident. J’avais eu accès à un labo purement Cisco à l’académie, cela m’a permis de bien me former sur les équipements Cisco, mais mon premier job au Nigéria, je devais travailler sur le call center de Virgin Nigéria et là encore j’ai été confronté à beaucoup d’autres équipements d’autres constructeurs autre que Cisco. Donc si moi qui avais accès à un labo aussi grand ai été confronté à une telle difficulté en entreprise, qu’en serait-il pour quelqu’un qui n’a pas fait de lab du tout durant sa formation.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Revenons maintenant à la préparation du CCIE, je vous avais un peu interrompu avec d’autres questions, tellement c’était intéressant.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai effectué la préparation de mon CCIE à Guangzhou. Le labo où je faisais ma préparation était souvent beaucoup sollicité dans la journée. La plupart des machines en bon état de marche sont occupées. Cette situation m’obligeait à plutôt travailler la nuit et me reposer dans la journée. J’ai travaillé comme cela pendant 6 à 7 mois.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si vous devez faire une estimation, vous consacriez combien d’heure aux labs en une journée durant cette phase de préparation&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je dormais environs 5 heures par jour, je consacrais une partie de mon temps aux cours CCNA que je donnais. En moyenne, je consacrais environs 12 heures aux labs durant la phase de préparation. Ces 12 heures par jour sont sans relâche, je n’avais même pas le temps de sortir manger quelque chose pendant&nbsp;quelques minutes et revenir. Je n’étais surtout pas seule, il y avait beaucoup d’autres jeunes chinois autant inspirés. Il y avait donc toujours quelqu’un pour filer un coup de main en cas de besoin.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Après la préparation, où avez-vous passé l’examen écrit du CCIE&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;:&nbsp;je l’ai fait à Guangzhou, en Chine. On était à trois à l’avoir fait, on s’attendait à ce que cela soit très difficile, mais on a pu le passer facilement. Ceci parce qu’on avait déjà beaucoup travaillé pendant plusieurs semaines. Jusque-là c’était encore le début, puisque le vrai challenge commençait avec la préparation du lab. On veillait beaucoup avec plein de scénarios de lab à faire.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: La préparation du lab CCIE, vous l’avez fait en combien de temps&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai fait le tout en un an, la préparation du written et du lab. La préparation du lab a duré environs 6 mois.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Dites-nous un peu comment s’est passé le voyage à Dubaï, les 8 heures de lab&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Après la préparation, quand le professeur juge que vous êtes prêt pour le lab, il dit toujours de ne pas compter sur le succès. D’habitude le premier essai permet de se familiariser à la façon dont les choses se passent. Quand je partais, je me suis mis dans la tête d’aller donner 1500 USD à Cisco. Il y avait un chinois qui planchait à Pékin, un autre qui voyageait aux états unis et moi j’ai choisi Dubaï. J’y suis allé trois jours avant le lab histoire de me familiariser à l’environnement. J’y avais rencontré un gars qui a fait l’examen 7 fois avant de passer, je me suis alors mis dans la tête que je donnerai le meilleur de moi-même et on verra bien le résultat. Ce qui m’a aussi beaucoup aidé, c’est la manière d’étudier des chinois, ils se donnent à fond quand ils veulent faire quelque chose. Durant cette phase de préparation, j’avais complètement oublié mes plaisirs pour m’y consacrer entièrement. Je ne voyais pratiquement plus mes amis, il y en avait qui croyaient que j’avais quitté la Chine. Le jour de l’examen, j’étais un peu toujours tendu au début. J’avais beaucoup de pression genre, tous les sacrifices que j’ai fait, j’étais la première femme Camerounaise à en arriver là et&nbsp;plein d’autres… Durant mon lab, j’ai tout fait jusqu’à un moment où je n’arrivais pas à pinguer un backbone, j’ai tout essayé sans succès. J’étais alors demandé à l’instructeur qui nous assistait si je suis obligé de pouvoir pinguer le backbone, il a commencé à rigoler et m’a dit que c’est obligatoire. Une fois de retour sur mon lab, j’avais commencé à un peu paniquer. J’ai essayé de me calmer et ai commencé à revoir mes configurations ligne par ligne, cela m’a permis de déceler à quel niveau se trouvait l’erreur et mon ping est passé.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Comment vous sentiez-vous dans l’attente des résultats&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: L’instructeur nous avait déjà expliqué comment se fera la correction. Il y a un script automatique qui corrige le lab d’abord, ce n’est que lorsque a plus de&nbsp;60% à la correction du script que l’instructeur va revoir le travail réalisé. Ceci&nbsp;pour voir s’il n’y a pas des erreurs que le script a laissé passer. Si après la correction du script, vous avez moins de 60%, ils ne regardent même pas. A la fin de l’examen, j’étais vraiment épuisé. Une fois rentré là où je logeais à Dubaï, j’avais voulu envoyer un mail à mon professeur et à mes amis pour leur annoncer que j’ai fini l’examen et que je vais pouvoir me reposer. Dès que j’ouvre ma boîte, je vois un mail de Cisco. J’ai alors refermé le mail d’abord. J’ai laissé carrément l’ordinateur pour regarder la télé pendant un moment. Après, je me suis décidé à l’ouvrir. Dès que j’ai cliqué sur le mail et ai vu «&nbsp;Congratulation&nbsp;» au début, je n’ai même plus pris la peine de lire le reste. J’ai sauté de joie. C’est deux jours après qu’un ami me demanda mon N° CCIE que je suis revenu ouvrir le mail pour le vérifier. Tellement j’étais contente de pouvoir réussir mon CCIE et surtout la première fois. J’ai automatiquement eu deux propositions de travail juste après avoir validé mon lab.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: C’était en quelle année l’aviez-vous passé votre CCIE&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je l’ai passé le 5 mai 2007</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Comment vous arrangez-vous pour les recertifications depuis&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Cela ne pose pas de problème puisque je travaille beaucoup sur des équipements Cisco. La première recertifications, je l’ai faite pendant que je travaillais sur un réseau de plus de 70 sites. Par contre pour la deuxième fois, j’ai préféré passer l’examen écrit du CCIE Security au lieu de reprendre encore le CCIE Routing and Switching. Je suis donc en train de me préparer actuellement pour le lab security. Toute fois ce n’est plus aussi évident d’avoir le temps pour la préparation puisque j’ai beaucoup&nbsp;de responsabilités au travail et je fais beaucoup plus de consultation à présent, je n’ai donc plus trop la main dans le cambouis.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Que conseillerez-vous aujourd’hui à quelqu’un qui a fait un CCNA et qui cherche à s’orienter, du R&amp;S, Security, voice, Wireless&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Tout dépend de qui le passionne vraiment. Le CCNA donne déjà les bonnes bases sur les réseaux, après c’est mieux de faire directement le CCNP. Une fois le CCNP obtenu, on peut maintenant faire un choix. Je prends l’exemple d’un spécialiste Voice qui déploie son réseau, la plupart des problèmes qu’il aura seront liés à l’infrastructure, de connexion ou de design du réseau. S’il n’a pas une bonne base en réseau, il aura toujours besoin d’un spécialiste R&amp;S pour venir le dépanner. Même si la personne ne passe pas le CCNP, c’est toujours mieux qu’il ait une bonne connaissance des réseaux professionnels. En regardant sur le marché, c’est Voice qui est en tête. Le R&amp;S n’est plus quelque chose de spécial puisque les gens sont nombreux à l’avoir. La sécurité aussi a du succès actuellement.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Parlez-nous un peu de votre première opportunité après le CCIE.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Avant de passer le CCIE, j’avais déjà quelques petits jobs en Chine. De retour de Dubaï, je me suis donné un mois de repos et ai repris mon travail à l’académie après. Je formais les ingénieurs qui venaient en formation à l’académie, mais j’attendais une bonne occasion pour rentrer chez moi. Ils voulaient ouvrir entre temps une nouvelle académie que je vais gérer, mais avant la concrétisation du projet, j’avais eu une opportunité de travail au Nigéria. Je voulais vraiment revenir en Afrique.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: N’aviez-vous pas peur une fois revenu en Afrique de ne pas avoir la possibilité d’exploiter toutes ces technologies que vous avez acquis&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: L’Afrique comme je le dis toujours est un virgin land (terrain vierge) et c’est à nous de revenir y déployer ces technologies qu’on a acquis ailleurs. Mon but a toujours été de retourner chez moi après la formation. J’étais aussi en discussion avec MTN au Cameroun qui voulait aussi m’embaucher, mais je ne voulais pas non plus. J’ai lu «&nbsp;Rich Dad Poor Dad&nbsp;» de Robert T Kiyosaki et essayais toujours de suivre ses conseils. On apprend beaucoup plus vite dans les petites sociétés que dans les grosses. On y a souvent beaucoup de responsabilités qui vous permettent de vite évoluer. J’ai alors choisi une startup à Lagos. Le gars aussi était un CCIE vraiment bon, il était consultant chez Barclays. Quand bien même tout le monde avait peur du Nigéria, j’ai pris le risque d’y aller. J’ai rejoint Lagos en novembre 2007. Pour MTN au Cameroun, ce n’était pas du consulting, j’allais être technicien dans un Datacenter. Mon séjour à Lagos m’a permis d’apprendre énormément de nouvelles choses. En 8 mois environs, j’ai travaillé avec 7 à 8 grandes sociétés avec plusieurs sites à travers le Nigéria. J’ai rejoint après&nbsp;Quanteq à Abuja. J’y avais géré un grand projet d’interconnexion des services publics, déploiement d’un Datacenter et même du dimensionnement de power system. Je travaillais plus en qualité de gestionnaire de projet mais je faisais aussi les configurations liées à la sécurité. Globalement, j’ai fait plus de trois ans au Nigéria. Cela fait un an que je suis venu au Cameroun, mais je vais encore retourner au Nigéria d’ici peu. Il y a beaucoup plus de compétition et de challenges qui poussent à toujours apprendre et à s’améliorer.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: En fonction de vos expériences et de tout le parcours que vous avez fait, comment pensez-vous que quelqu’un qui travaille et qui prépare des certifications parallèlement doit s’y prendre pour y arriver&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Actuellement, je fais exactement la même chose. Tout en travaillant, je me prépare pour le lab sécurité. Je dis toujours que la meilleure des choses, c’est la gestion du temps. Il faut surtout savoir bien gérer son temps. Quand j’étais à Lagos, je me levais tous les matins à 4h du matin parce qu’à 5h on doit quitter la maison pour arriver au travail à 8h ou à 9h, surtout à cause des embouteillages. J’ai alors téléchargé toutes mes vidéos de cours de sécurité sur mon ordinateur et même sur mon téléphone. Je profitais alors du temps passé dans les embouteillages pour étudier. Cela me faisait donc 3h le matin à l’aller et 3h le soir au retour que je consacrais à mes cours. J’ai dû m’organiser comme cela pendant 2 à 3 mois. Il faut donc pouvoir se donner le temps. C’est vrai qu’il va falloir limiter pas mal de chose comme les sorties et quelques distractions avec les amis. J’ai aussi remarqué que les gens cherchent toujours la motivation, je pense qu’il faut se motiver soit même en s’entourant des gens qui partagent les mêmes visions et qui peuvent donc vous aider à atteindre vos objectifs.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges&nbsp;</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">: Je voudrais bien savoir comment la plupart des hommes que vous rencontrez dans votre carrière vous regardent, je veux dire étant femme, vous avez relevé pleins de défis d’homme.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Il n’y a pas beaucoup de femmes dans le domaine c’est vrai, mais j’en ai rencontré pas mal à Lagos. Il y avait des gens qui m’appelaient Mr Braun jusqu’à ce qu’ils me rencontrent et sont surpris que je sois une femme. J’ai toujours été en compétition avec les garçons depuis mon enfance, j’avais un grand frère avec qui je compétais toujours. Bref, j’ai toujours aimé depuis mon enfance faire des choses dites d’homme.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Est-ce que vous avez un dernier mot à l’attention des gens comme moi qui rêvent du CCIE, histoire de nous donner un coup de pouce.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Tout le peut arriver à être CCIE Cisco ou encore d’autres certifications Microsoft, SAP ou autre, l’essentiel est de travailler pour et de ne surtout pas se décourager. Je sais bien que tu peux le faire et tu peux le faire mieux que moi, je te lance donc ce challenge. Je vous souhaite aussi beaucoup de courage.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: merci beaucoup Hilda pour les encouragements et surtout pour la disponibilité dont vous avez fait preuve pour qu’on puisse concrétiser cet entretien. La synchronisation de nos emplois du temps pour le faire n’était toujours pas évidente mais vous étiez toujours disponible pour un nouveau rendez-vous. Merci et tout le plaisir a été pour nous de vous avoir reçu.</span></p>','news_1.jpg','Panawe',1,9,'2017-01-04 09:19:52','2017-01-05 09:45:05',1),(2,'Le plus jeune Africain certifié CCNA ','2017-01-04','<p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Uriel Tiinga</strong><span style=\"background-color: transparent;\">&nbsp;CCNA Numéro CSCO13087371 passe en classe de 1ère C au Collège Protestant d’Agbalepedogan, à Lomé au TOGO</span></p><p>&nbsp;La certification CCNA (Cisco Certified Network Associate) valide la capacité à installer, opérer et dépanner un réseau informatique sécurisé de petite à moyenne taille.</p><p>Il a passé son examen CCNA en anglais. Dans les Ecoles d’Ingénieurs, même aux USA, la formation qui prépare à l’examen CCNA est dispensée entre la 3eme et la 4eme année d’Université. Cependant, au centre de formation de IPNET EXPERTS SA, à Lomé au Togo, non seulement diplômés (BTS, Licence Master, etc.) et professionnels de l’informatique, mais aussi collégiens et lycéens dès l’âge de 13 ans, viennent suivre la formation CCNA, entre autres.</p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Uriel Tiinga</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;,CCNA numéro CSCO13087371, a obtenu son sésame le 15 Octobre 2016 avec un score de 910 points sur 1 000. Il fera, à la rentrée 2016-2017, la classe de 1ère C au Collège Protestant d’Agbalépédogan à Lomé au Togo. Depuis l’âge de 12 ans, il suit régulièrement des cours informatiques : Microsoft Windows 8 (MCSA exam 70-687 et MCSA exam 70-688), Programmation Java, Construction de sites Web, Déploiement d’un réseau VoIP avec Elastix. Son objectif, avec le CCNA en poche, faire un stage en entreprise les vacances prochaines et préparer d’autres certifications (CCNA Security, MCSA Windows Server 2012), si possible avant son entrée à l’Université, ou il compte étudier le Génie Informatique.</span></p><p>Il a suivi toutes ces formations, y compris le CCNA, à IPNET EXPERTS SA, intégrateur de solutions et centre de formations CISCO, Microsoft, RedHat Enterprise Linux, VMware, Oracle et NetApp.</p><p>Le record mondial du plus jeune certifié CCNA s’appelle Vishalini, une indienne âgée de 11 ans au moment où elle a eu son CCNA, elle a ensuite obtenu son CCIE (written) à l’âge de 13 ans et demie.</p><p>Depuis l’année 2013,&nbsp;<strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">IPNET EXPERTS SA&nbsp;</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">a conçu un programme de formations informatiques pour Collégiens et Lycéens dont nous avons demandé l’adoption, ne serait-ce que partielle, dans l’enseignement, au moins par les établissements qui disposent déjà d’une salle informatique. Plus de 2 500 brochures dudit programme ont été gratuitement distribuées, notamment aux Proviseurs de tous les Collèges et Lycées de Lomé (Privés ou publics, laïcs ou confessionnels), à une partie des établissements scolaires des villes de Sokodé et Kara.</span></p><p>Ces mêmes formations sont offertes à IPNET EXPERTS SA toutes les vacances. Ce succès du jeune Uriel Tiinga montre que les premiers résultats positifs de ce programme de formation commencent à tomber.</p><p>Bien entendu, certaines des autorités des Ministère de tutelle d’alors ont reçu leurs copies de la brochure et des places gratuites pour inscrire leurs enfants lors des sessions de formation des vacances 2013.</p><p>Télécharger les documents du programme de formation informatique pour Collégiens et Lycéens :</p><p><a href=\"http://www.ipnetexperts.com/images/Fichierss_PDF/BROCHURE%20-%20INFORMATIQUES%20POUR%20%20COLLEGIENS%20VER2.0.pdf\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">Brochure</a></p><p><a href=\"http://www.ipnetexperts.com/images/Fichierss_PDF/POSTER%20%20-%20INFORMATIQUE%20POUR%20COLLEGIENS.pdf\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">Poster</a></p>','news_2.jpg','Panawe',1,8,'2017-01-04 09:23:58','2017-01-05 09:48:54',1),(3,'Interview du DG de iPNet Experts S.A ','2017-01-04','<p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">De nombreuses opportunités d’emplois offertes par internet ne sont pas saisies par les jeunes en général et ceux du Togo en particulier. Le manque d’informations de la part de ces jeunes pourrait être le principal handicap à l’origine de cette situation.</span></p><p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">Convaincu de l’impact d’internet sur le développement du continent africain à l’avenir, la société IPNet experts S.A spécialisée dans la formation en informatique a initié à l’endroit d’un groupe de jeunes togolais, une formation sur le thème ‘’comment le développement d’internet va impacter l’humanité ?’’.</span></p><p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">Se basant sur des exemples concrets et chiffrés, M.Pawou BATANA le directeur général de cette structure organisatrice de la rencontre, a montré l’importance d’internet dans la révolution mondiale.</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Pourquoi avoir initié une formation sur l’impact d’internet sur l’humanité ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Nous sommes surpris de savoir que dans notre pays , les jeunes ne sont pas informés. Le plus souvent, ils se plaignent du chômage. Nous nous pensons qu’à l’avenir, il y aura beaucoup d’opportunités d’emplois pour les jeunes. Si les gens développent les compétences dans les domaines où il y a une forte demande, ils trouveront du travail.</span></p><p>Nous avons montré comment la révolution internet va impacter l’humanité en nous servant de 3 exemples dont 2 aux USA et un autre au Ghana.</p><p>Aux USA sur la période 2010 à 2020, il va avoir 51 000 diplômés niveau BAC+4 en informatique pour une offre d’emploi de 122 000 par an ; donc par an sur cette période, il y aura 2,4 fois plus d’emplois que de demandeurs d’emplois. Et à l’horizon 2020, il y aura aux USA 400 000 étudiants dans les universités en informatique. Dans le même temps, il y aura 1 million 400 mille emplois, ce qui constitue un gap de 1 million de mains d’œuvre à rechercher.</p><p>Ici au Togo faute de chiffres, on ne peut pas prévoir avec exactitude le nombre d ‘emplois qui seront créés. Au Ghana, le gouvernement a investi près de 5 mille milliards de FCFA pour construire un quartier high tech où il y aura de l’emploi pour 25 mille habitants, et des tours dont une qui comporte 75 étages. Ces tours vont abriter l’ensemble des acteurs des technologies et de l’information, donc de grandes firmes informatiques du monde qui vont créer 50 000 emplois. Ce sera le plus important centre du genre en Afrique. C’est dire que c’est un peu la Sillicon Valley bis.Et donc, la révolution informatique ou la révolution internet en Afrique sera conduite depuis le Ghana en Gold City.</p><p>Ces exemples montrent comment la grande révolution dans laquelle nous sommes entrés depuis les années 2010 a profondément impacté l’humanité, créant beaucoup d’emplois pour la jeunesse.</p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Est-ce qu’au Togo des atouts existent pour amener les jeunes à saisir des opportunités d’emplois via internet ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Il y a déjà des actions qui sont déjà engagées. Le gouvernement a investi par exemple une quinzaine de milliard de FCFA pour bâtir les infrastructures du réseau internet. Il s’agira de tirer les fibres optiques , de mettre au point des échangeurs informatiques pour permettre le raccordement d’un ministère à l’autre ; lorsque cette première phase du travail sera achevée, on assistera probablement au lancement des divers projets e-administration ; c’est dire que il peut s’agir d’une banque de données sur les infrastructures scolaires, d’une banque de données sur l’état civil central, sur les permis de conduire et sur les véhicules dans le pays. Et chaque projet est lui-même créateur d’emplois et permet une meilleure gouvernance ; ce qui va accélérer le développement de notre pays.</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Comment à IPNet vous pensez faire de manière à amener les jeunes à capter les opportunités d’emplois en vue grâce à Internet, pour leur permettre de sortir du chômage ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: C’est pour ça que « IPNET experts » compte initier à partir de 2014 une série de formations destinées aux jeunes. Nous avons plusieurs programmes. Le premier est destiné aux jeunes diplômés en informatique, ou dans un domaine connexe pour des gens qui ont effectué d’autres études mais qui voudraient évoluer dans une carrière informatique.</span></p><p>C’est un programme de 15 mois à raison de 30% de cours théoriques et 70% de travaux pratiques, pour pouvoir former des gens opérationnels et utiles pour les entreprises. Ils pourront travailler au Togo, en Afrique, en Europe ou en Amérique. Le 2ème programme, c’est le programme informatique pour les managers ; il s’agira de prendre des gens spécialisés en gestion, contrôle de gestion, marketing, systèmes d’information pour leur assurer une formation dans les domaines comme les logiciels de gestion financière et comptable, de gestion de projets, de stocks, d’achats, de facturation, etc. Il sera également question d’apprendre des logiciels de gestion électronique et même des logiciels de gestion de communication.</p><p>Ce que nous attendons, c’est que les gens que ce soit en autodidacte, ou en venant suivre des formations chez nous, commencent à développer des compétences qui seront les plus recherchées demain sur le marché.</p><p>Source : |&nbsp;<a href=\"http://www.icilome.com/nouvelles/news.asp?id=11&amp;idnews=765838\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">icilome</a></p>','news_3.jpg','icilome.com',1,3,'2017-01-04 09:26:58','2017-01-05 03:09:57',1),(4,'Livre - Informatique : les métiers porteurs ','2017-01-04','<p class=\"ql-align-justify\">Par Pawou P. BATANA, Directeur Général du Groupe IPNET, Diplômé de DePaul University, School of Computing à Chicago aux USA, vient de publier un livre clef que toute personne, désireuse d’entreprendre des études informatiques à l’Université ou une formation professionnelle en informatique dans un centre spécialisé, devrait absolument lire. Le titre du livre est «&nbsp;INFORMATIQUE&nbsp;: LES METIERS PORTEURS&nbsp;»</p><p class=\"ql-align-justify\">Quelles sont les familles de métiers en informatique et les domaines de spécialisations les plus porteurs sur le marché du travail, à court et moyen termes&nbsp;? Quels sont les axes autours desquels les différents acteurs peuvent travailler en vue d’utiliser l’informatique comme outil de lutte contre le chômage&nbsp;? Quelle est la situation en termes de demande d’expertise en informatique dans les régions du globe qui pourraient aussi constituer des destinations de choix aux jeunes Africains (USA, Europe, Konza Technology City au Kenya, Hope City au Ghana, etc.). Pourquoi les certifications professionnelles sont si importantes en informatique&nbsp;? Lycéens, parents d’élèves, demandeurs d’emplois en informatique ou non, et mêmes certains professionnels pourraient trouver dans ce livre des réponses aux questions qu’ils se posent.</p><p class=\"ql-align-justify\"><br></p><p class=\"ql-align-justify\"><br></p><p class=\"ql-align-justify\"><br></p><p class=\"ql-align-justify\"><br></p><p class=\"ql-align-justify\"><br></p><h1 class=\"ql-align-justify\"><a href=\"http://www.ipnetexperts.com/informatique.pdf\" target=\"_blank\"><strong>Télécharger le livre</strong></a></h1>','news_4.jpg','Pawou P. BATANA',1,10,'2017-01-05 02:17:46','2017-01-24 09:41:14',1);
/*!40000 ALTER TABLE `NEWS` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ONLINE_REGISTRATION`
--

DROP TABLE IF EXISTS `ONLINE_REGISTRATION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `ONLINE_REGISTRATION` (
  `ONLINE_REGISTRATION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `USER_ID` bigint(20) DEFAULT NULL,
  `COLLEGE_ID` mediumint(9) DEFAULT NULL,
  `CURRENT_DIPLOMA` varchar(100) DEFAULT NULL,
  `SCHOOLYEAR_ID` mediumint(9) DEFAULT NULL,
  `DECISION` text,
  `COMMENTS` text,
  `STATUS` tinyint(4) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`ONLINE_REGISTRATION_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ONLINE_REGISTRATION`
--

LOCK TABLES `ONLINE_REGISTRATION` WRITE;
/*!40000 ALTER TABLE `ONLINE_REGISTRATION` DISABLE KEYS */;
INSERT INTO `ONLINE_REGISTRATION` VALUES (1,5,NULL,NULL,NULL,NULL,NULL,0,'2017-01-08 10:02:02','2017-01-08 10:02:02',1),(2,6,NULL,NULL,NULL,NULL,NULL,0,'2017-01-09 07:08:28','2017-01-09 07:08:28',1),(3,7,NULL,NULL,NULL,NULL,NULL,0,'2017-01-09 07:24:59','2017-01-09 07:24:59',1),(4,8,NULL,NULL,NULL,NULL,NULL,0,'2017-01-09 07:27:01','2017-01-09 07:27:01',1),(5,9,NULL,NULL,NULL,NULL,NULL,0,'2017-01-09 07:29:45','2017-01-09 07:29:45',1),(6,10,4,NULL,1,NULL,'<p>Juste un test</p>',0,'2017-01-15 08:37:20','2017-01-15 08:37:20',1),(7,11,3,NULL,2,NULL,NULL,0,'2017-01-15 08:45:40','2017-01-15 08:45:40',1),(8,12,3,NULL,1,NULL,NULL,0,'2017-01-15 08:56:59','2017-01-15 08:56:59',1),(9,13,4,'licence en sociologie',2,NULL,'<p>je suis un jeune passionné d\'informatique qui malheureusement a trouvé sa voie un peu tard vu que j\'ai fais la série A4 puis après je me suis inscris en sociologie où je me plait pas vraiment je passais toute mes journées à m\'intérrésser à d\'autres choses que la sociologie en occurrence l\'informatique . C\'est en deuxième année que j\'ai découvert que j\'avais un dont pour ça et que je le gâcherais si je ne m\'y forme pas. alors savoir qu\'une école de votre poids ouvre un programme d\'étude académique me réjouis au plus haut point. le petit problème actuellement est que vu le travail que je fais actuellement, je n\'ai que les soir pour me former alors si vous offrez des cours du soir alors je suis entièrement partant pour l\'année 2017-2018.</p>',0,'2017-01-31 16:42:08','2017-01-31 16:42:08',1),(10,14,1,'BTS ARLE (Administration de Réseaux Locaux d\'Entreprise)',2,NULL,NULL,0,'2017-02-13 11:18:46','2017-02-13 11:18:46',1),(11,15,1,'Bac2',2,NULL,NULL,0,'2017-02-14 00:03:05','2017-02-14 00:03:05',1),(12,16,1,'BAC2 serie D',2,NULL,NULL,0,'2017-02-20 22:16:37','2017-02-20 22:16:37',1),(13,17,NULL,NULL,NULL,NULL,NULL,0,'2017-02-26 08:16:47','2017-02-26 08:16:47',1),(14,18,1,NULL,2,NULL,'<p><span style=\"color: rgb(38, 38, 38); background-color: rgb(254, 254, 254);\">Watch the Academy Awards live with CNN Entertainment as we provide the latest updates on the big moments and the night\'s winners.</span></p>',0,'2017-02-27 05:30:41','2017-02-27 05:30:41',1),(15,19,3,NULL,2,NULL,NULL,0,'2017-02-27 06:53:04','2017-02-27 06:53:04',1),(16,20,2,NULL,2,NULL,'<p>A</p>',0,'2017-02-27 06:55:09','2017-02-27 06:55:09',1),(17,21,3,NULL,2,NULL,'<p>TEST</p>',0,'2017-02-27 06:59:36','2017-02-27 06:59:36',1),(18,22,NULL,NULL,NULL,NULL,NULL,0,'2017-02-27 07:03:16','2017-02-27 07:03:16',1),(19,23,2,'BAC 2 série D',1,NULL,NULL,0,'2017-03-16 09:31:28','2017-03-16 09:31:28',1),(20,24,NULL,NULL,NULL,NULL,NULL,0,'2017-03-23 15:29:50','2017-03-23 15:29:50',1),(21,25,NULL,NULL,NULL,NULL,NULL,0,'2017-03-29 08:57:17','2017-03-29 08:57:17',1),(22,26,1,'BEPC',2,NULL,'<p>BAC D en préparation</p>',0,'2017-03-29 14:14:49','2017-03-29 14:14:49',1),(23,27,1,'bac',2,NULL,NULL,0,'2017-03-30 08:14:20','2017-03-30 08:14:20',1),(24,28,4,'bepc',2,NULL,'<p>Je suis élève en terminale D au Gabon.</p>',0,'2017-04-05 19:16:56','2017-04-05 19:16:56',1),(25,29,1,'Brevet d\'Etude du Premier Cycle (BEPC)',2,NULL,'<p>Bonsoir !</p><p><br></p><p>Je suis en classe de <strong>Terminale</strong> <strong>D</strong> <span class=\"ql-font-serif\">au</span><strong class=\"ql-font-serif\"> LYCÉE PAUL INDJENDJET GONDJOUT</strong> (établissement d\'enseignement secondaire à Libreville, Gabon). J\'aimerai poursuivre mes études dans les sciences de l\'informatique après l\'obtention de mon diplôme (Baccalauréat). Je suis passionné de nouvelles technologies et de tout ce qui tourne autours de l\'informatique. J\'ai cette passion en moi depuis la classe de 4E où j\'eus mon premier ordinateur personnel (<strong>PC</strong>), un cadeau de mon père... Cette formation, j\'aimerai la suivre à <strong class=\"ql-font-serif\">iP Net Institute of Technologie</strong><span class=\"ql-font-serif\">. En effet je crois recevoir</span><span class=\"ql-font-serif\" style=\"color: rgb(68, 68, 68);\"> à</span><strong class=\"ql-font-serif\" style=\"color: rgb(68, 68, 68);\"> iPNetIT</strong><span class=\"ql-font-serif\"> un enseignement de qualité, devenir un ingénieur et un expert en informatique. Telles sont les raisons pour lesquelles je viens m\'inscrire en ligne via votre site web.</span></p><p><br></p><p><span class=\"ql-font-serif\">Merci. </span></p>',0,'2017-04-08 00:37:01','2017-04-08 00:37:01',1);
/*!40000 ALTER TABLE `ONLINE_REGISTRATION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `OPERATION`
--

DROP TABLE IF EXISTS `OPERATION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `OPERATION` (
  `OPERATION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `LOG` varchar(500) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `OPERATION_TYPE_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`OPERATION_ID`),
  KEY `OPERATION_TYPE_ID` (`OPERATION_TYPE_ID`),
  CONSTRAINT `FK_OPERATION_1` FOREIGN KEY (`OPERATION_TYPE_ID`) REFERENCES `OPERATION_TYPE` (`OPERATION_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `OPERATION`
--

LOCK TABLES `OPERATION` WRITE;
/*!40000 ALTER TABLE `OPERATION` DISABLE KEYS */;
/*!40000 ALTER TABLE `OPERATION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `OPERATION_TYPE`
--

DROP TABLE IF EXISTS `OPERATION_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `OPERATION_TYPE` (
  `OPERATION_TYPE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`OPERATION_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `OPERATION_TYPE`
--

LOCK TABLES `OPERATION_TYPE` WRITE;
/*!40000 ALTER TABLE `OPERATION_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `OPERATION_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PARAMETER`
--

DROP TABLE IF EXISTS `PARAMETER`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PARAMETER` (
  `PARAMETER_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(15) NOT NULL,
  `DATA_TYPE` varchar(50) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `DISPLAY_NAME` varchar(50) DEFAULT NULL,
  `INPUT_TYPE` varchar(50) DEFAULT NULL,
  `PARAMETER_SQL` varchar(2000) DEFAULT NULL,
  `PARAMETER_VALUES` varchar(2000) DEFAULT NULL,
  `MAX_LENGTH` varchar(3) DEFAULT NULL,
  `SIZE` varchar(3) DEFAULT NULL,
  PRIMARY KEY (`PARAMETER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='PARAMETER';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PARAMETER`
--

LOCK TABLES `PARAMETER` WRITE;
/*!40000 ALTER TABLE `PARAMETER` DISABLE KEYS */;
/*!40000 ALTER TABLE `PARAMETER` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PARENT`
--

DROP TABLE IF EXISTS `PARENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PARENT` (
  `PARENT_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `PROFESSION` varchar(100) DEFAULT NULL,
  `WORKPLACE` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `USER_ID` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`PARENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PARENT`
--

LOCK TABLES `PARENT` WRITE;
/*!40000 ALTER TABLE `PARENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `PARENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PAYMENT`
--

DROP TABLE IF EXISTS `PAYMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PAYMENT` (
  `PAYMENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `PAYMENT_DATE` date NOT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `REBATE` decimal(10,0) DEFAULT '0',
  `COMMENT` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `STUDENT_TUITION_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`PAYMENT_ID`),
  KEY `FK_PAYMENT_2` (`STUDENT_TUITION_ID`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PAYMENT`
--

LOCK TABLES `PAYMENT` WRITE;
/*!40000 ALTER TABLE `PAYMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `PAYMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PAYMENT_HISTORY`
--

DROP TABLE IF EXISTS `PAYMENT_HISTORY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PAYMENT_HISTORY` (
  `PAYMENT_HISTORY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `PAYMENT_ID` varchar(50) DEFAULT NULL,
  `PAYMENT_METHOD` varchar(50) DEFAULT NULL,
  `PAYER_STATUS` varchar(20) DEFAULT NULL,
  `EMAIL` varchar(100) DEFAULT NULL,
  `FIRST_NAME` varchar(100) DEFAULT NULL,
  `LAST_NAME` varchar(100) DEFAULT NULL,
  `PAYER_ID` varchar(50) DEFAULT NULL,
  `PHONE` varchar(20) DEFAULT NULL,
  `COUNTRY_CODE` varchar(2) DEFAULT NULL,
  `BA_LINE1` varchar(100) DEFAULT NULL,
  `BA_LINE2` varchar(100) DEFAULT NULL,
  `BA_CITY` varchar(100) DEFAULT NULL,
  `BA_COUNTRY_CODE` varchar(2) DEFAULT NULL,
  `BA_POSTAL_CODE` varchar(10) DEFAULT NULL,
  `BA_STATE` varchar(2) DEFAULT NULL,
  `SP_LINE1` varchar(100) DEFAULT NULL,
  `SP_LINE2` varchar(100) DEFAULT NULL,
  `SP_CITY` varchar(100) DEFAULT NULL,
  `SP_COUNTRY_CODE` varchar(2) DEFAULT NULL,
  `SP_POSTAL_CODE` varchar(10) DEFAULT NULL,
  `SP_STATE` varchar(2) DEFAULT NULL,
  `CART` varchar(50) DEFAULT NULL,
  `CURRENCY` varchar(5) DEFAULT NULL,
  `PAYMENT_MODE` varchar(25) DEFAULT NULL,
  `TRANSACTION_STATE` varchar(20) DEFAULT NULL,
  `PROTECTION_ELIGIBILITY` varchar(50) DEFAULT NULL,
  `PROTECTION_ELIGIBILITY_TYPE` varchar(100) DEFAULT NULL,
  `MERCHANT_ID` varchar(50) DEFAULT NULL,
  `DESCRIPTION` text,
  `PAYMENT_STATE` varchar(50) DEFAULT NULL,
  `AMOUNT` double DEFAULT NULL,
  `FEE` double DEFAULT NULL,
  `USER_ID` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `PAYMENT_TYPE_ID` mediumint(9) NOT NULL,
  `PROJECT_ID` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`PAYMENT_HISTORY_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `FK_PAYMENT_HISTORY_PT_1` (`PAYMENT_TYPE_ID`),
  KEY `FK_PAYMENT_HISTORY_PJ_1` (`PROJECT_ID`),
  CONSTRAINT `FK_PAYMENT_HISTORY_PJ_1` FOREIGN KEY (`PROJECT_ID`) REFERENCES `PROJECT` (`PROJECT_ID`),
  CONSTRAINT `FK_PAYMENT_HISTORY_PT_1` FOREIGN KEY (`PAYMENT_TYPE_ID`) REFERENCES `PAYMENT_TYPE` (`PAYMENT_TYPE_ID`),
  CONSTRAINT `FK_PAYMENT_HISTORY_USER_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PAYMENT_HISTORY`
--

LOCK TABLES `PAYMENT_HISTORY` WRITE;
/*!40000 ALTER TABLE `PAYMENT_HISTORY` DISABLE KEYS */;
/*!40000 ALTER TABLE `PAYMENT_HISTORY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PAYMENT_TYPE`
--

DROP TABLE IF EXISTS `PAYMENT_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PAYMENT_TYPE` (
  `PAYMENT_TYPE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `FREQUENCY` varchar(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`PAYMENT_TYPE_ID`),
  UNIQUE KEY `UNIQUE_PAYMENT_TYPE` (`NAME`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PAYMENT_TYPE`
--

LOCK TABLES `PAYMENT_TYPE` WRITE;
/*!40000 ALTER TABLE `PAYMENT_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `PAYMENT_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PAY_TYPE`
--

DROP TABLE IF EXISTS `PAY_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PAY_TYPE` (
  `PAY_TYPE_ID` tinyint(4) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`PAY_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PAY_TYPE`
--

LOCK TABLES `PAY_TYPE` WRITE;
/*!40000 ALTER TABLE `PAY_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `PAY_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `POSITION`
--

DROP TABLE IF EXISTS `POSITION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `POSITION` (
  `POSITION_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `RANK` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`POSITION_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `POSITION`
--

LOCK TABLES `POSITION` WRITE;
/*!40000 ALTER TABLE `POSITION` DISABLE KEYS */;
INSERT INTO `POSITION` VALUES (3,'Directeur Général','2017-01-08 09:12:03','2017-01-08 16:57:11',1,1),(4,'Chef du Département Sécurité Informatique','2017-01-08 10:10:43','2017-01-08 16:54:51',1,4),(5,'Directeur Général Adjoint','2017-01-08 16:53:42','2017-01-08 16:57:25',1,2),(6,'Directeur des Etudes','2017-01-08 16:54:11','2017-01-08 16:54:11',1,3),(7,'Chef du Departement Réseaux','2017-01-08 16:55:52','2017-01-08 16:56:04',1,5),(8,'Chef du Departement Systèmes','2017-01-08 16:56:36','2017-01-08 16:56:44',1,6),(9,'Adjoint au Chef du Département Réseaux','2017-01-08 16:59:10','2017-01-08 16:59:10',1,7),(10,'Formateur Réseaux','2017-01-08 16:59:49','2017-01-08 16:59:49',1,8),(11,'Formateur COMPTIA  et Microsoft','2017-01-08 17:00:27','2017-01-08 17:00:27',1,9),(12,'Chef du Département Génie Logiciel','2017-01-09 07:19:28','2017-01-09 20:43:42',1,3);
/*!40000 ALTER TABLE `POSITION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `PROJECT`
--

DROP TABLE IF EXISTS `PROJECT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `PROJECT` (
  `PROJECT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(100) NOT NULL,
  `DESCRIPTION` text NOT NULL,
  `PROJECTED_START_DATE` date DEFAULT NULL,
  `PROJECTED_END_DATE` date DEFAULT NULL,
  `START_DATE` date DEFAULT NULL,
  `END_DATE` date DEFAULT NULL,
  `BUDGET` decimal(10,0) DEFAULT NULL,
  `SPONSORS` text,
  `STATUS` tinyint(4) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`PROJECT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `PROJECT`
--

LOCK TABLES `PROJECT` WRITE;
/*!40000 ALTER TABLE `PROJECT` DISABLE KEYS */;
/*!40000 ALTER TABLE `PROJECT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `QNA`
--

DROP TABLE IF EXISTS `QNA`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `QNA` (
  `QNA_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `ANSWER_ID` bigint(20) NOT NULL,
  `QUESTION_ID` bigint(20) NOT NULL,
  `IS_CORRECT` tinyint(4) NOT NULL,
  `UT_ID` bigint(20) NOT NULL,
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`QNA_ID`),
  KEY `QUESTION_ID` (`QUESTION_ID`),
  KEY `ANSWER_ID` (`ANSWER_ID`),
  KEY `UT_ID` (`UT_ID`),
  CONSTRAINT `FK_QNA_1` FOREIGN KEY (`QUESTION_ID`) REFERENCES `QUESTION` (`QUESTION_ID`),
  CONSTRAINT `FK_QNA_2` FOREIGN KEY (`ANSWER_ID`) REFERENCES `ANSWER` (`ANSWER_ID`),
  CONSTRAINT `FK_QNA_3` FOREIGN KEY (`UT_ID`) REFERENCES `USERS_TEST` (`UT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `QNA`
--

LOCK TABLES `QNA` WRITE;
/*!40000 ALTER TABLE `QNA` DISABLE KEYS */;
/*!40000 ALTER TABLE `QNA` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `QUESTION`
--

DROP TABLE IF EXISTS `QUESTION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `QUESTION` (
  `QUESTION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `BODY` text NOT NULL,
  `SCORE` mediumint(9) NOT NULL DEFAULT '0',
  `NBR_ANSWER` tinyint(4) NOT NULL DEFAULT '1' COMMENT 'NUMBER OF ANSWERS',
  `DISPLAY_NBR_ANSWER` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1= DISPLAY NUMBER OF ANSWERS, 0= DO NOT DISPLAY NUMBER OF ANSWERS',
  `ANSWER_EXPLANATION` text,
  `SL_ID` bigint(20) DEFAULT NULL,
  `IS_PUBLIC` tinyint(4) NOT NULL DEFAULT '1' COMMENT '0= Not shown in random test, 1= Shown in Random test',
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `RATING_ID` mediumint(9) NOT NULL,
  `SUBJECT_ID` mediumint(9) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`QUESTION_ID`),
  KEY `RATING_ID` (`RATING_ID`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `LEVEL_ID` (`LEVEL_ID`),
  CONSTRAINT `FK_QUESTION_1` FOREIGN KEY (`RATING_ID`) REFERENCES `RATING` (`RATING_ID`),
  CONSTRAINT `FK_QUESTION_2` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_QUESTION_3` FOREIGN KEY (`LEVEL_ID`) REFERENCES `LEVELS` (`LEVEL_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='QUESTION';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `QUESTION`
--

LOCK TABLES `QUESTION` WRITE;
/*!40000 ALTER TABLE `QUESTION` DISABLE KEYS */;
/*!40000 ALTER TABLE `QUESTION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `RATING`
--

DROP TABLE IF EXISTS `RATING`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `RATING` (
  `RATING_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(15) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`RATING_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='RATING';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `RATING`
--

LOCK TABLES `RATING` WRITE;
/*!40000 ALTER TABLE `RATING` DISABLE KEYS */;
/*!40000 ALTER TABLE `RATING` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SALARY`
--

DROP TABLE IF EXISTS `SALARY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SALARY` (
  `SALARY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `EFFECTIVE_DATE` date NOT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `COMMENT` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TEACHER_ID` bigint(20) NOT NULL,
  `PAY_TYPE_ID` tinyint(4) NOT NULL,
  PRIMARY KEY (`SALARY_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  KEY `PAY_TYPE_ID` (`PAY_TYPE_ID`),
  CONSTRAINT `FK_SALARY_2` FOREIGN KEY (`PAY_TYPE_ID`) REFERENCES `PAY_TYPE` (`PAY_TYPE_ID`),
  CONSTRAINT `FK_SALARY_HISTORY_1` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SALARY`
--

LOCK TABLES `SALARY` WRITE;
/*!40000 ALTER TABLE `SALARY` DISABLE KEYS */;
/*!40000 ALTER TABLE `SALARY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SALARY_PAYMENT`
--

DROP TABLE IF EXISTS `SALARY_PAYMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SALARY_PAYMENT` (
  `SALARY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `PAYMENT_DATE` date DEFAULT NULL,
  `PAYROLL_BEGIN_DATE` date DEFAULT NULL,
  `PAYROLL_END_DATE` date DEFAULT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `COMMENT` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TEACHER_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`SALARY_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  CONSTRAINT `FK_SALARY_1` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SALARY_PAYMENT`
--

LOCK TABLES `SALARY_PAYMENT` WRITE;
/*!40000 ALTER TABLE `SALARY_PAYMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `SALARY_PAYMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SCHOOLING`
--

DROP TABLE IF EXISTS `SCHOOLING`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SCHOOLING` (
  `SCHOOLING_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `DESCRIPTION` text,
  `EVENT_DATE` date DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `EVENT_TYPE_ID` tinyint(4) NOT NULL,
  `STUDENT_ID` bigint(20) DEFAULT NULL,
  `TEACHER_ID` bigint(20) DEFAULT NULL,
  `TERM_ID` mediumint(9) DEFAULT NULL,
  `SCHOOLYEAR_ID` mediumint(9) DEFAULT NULL,
  PRIMARY KEY (`SCHOOLING_ID`),
  KEY `EVENT_TYPE_ID` (`EVENT_TYPE_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  KEY `TERM_ID` (`TERM_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_DISCIPLINE_1` FOREIGN KEY (`EVENT_TYPE_ID`) REFERENCES `EVENT_TYPE` (`EVENT_TYPE_ID`),
  CONSTRAINT `FK_DISCIPLINE_2` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`),
  CONSTRAINT `FK_SCHOOLING_3` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`),
  CONSTRAINT `FK_SCHOOLING_4` FOREIGN KEY (`TERM_ID`) REFERENCES `TERM` (`TERM_ID`),
  CONSTRAINT `FK_SCHOOLING_5` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SCHOOLING`
--

LOCK TABLES `SCHOOLING` WRITE;
/*!40000 ALTER TABLE `SCHOOLING` DISABLE KEYS */;
/*!40000 ALTER TABLE `SCHOOLING` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SCHOOLYEAR`
--

DROP TABLE IF EXISTS `SCHOOLYEAR`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SCHOOLYEAR` (
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(10) NOT NULL COMMENT 'example: 1999-2000',
  `DESCRIPTION` varchar(100) DEFAULT NULL,
  `BEGIN_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `END_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SCHOOLYEAR`
--

LOCK TABLES `SCHOOLYEAR` WRITE;
/*!40000 ALTER TABLE `SCHOOLYEAR` DISABLE KEYS */;
INSERT INTO `SCHOOLYEAR` VALUES (1,'2016-2017','ANNEE UNIVERSITAIRE 2016-2017','2016-09-01 04:00:00','2017-06-25 04:00:00','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(2,'2017-2018','ANNEE UNIVERSITAIRE 2017-2018','2017-09-01 04:00:00','2018-06-25 04:00:00','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(3,'2018-2019','ANNEE UNIVERSITAIRE 2018-2019','2018-09-01 04:00:00','2019-06-25 04:00:00','2017-01-04 06:52:21','2017-01-04 06:52:21',1);
/*!40000 ALTER TABLE `SCHOOLYEAR` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SENROLLMENT`
--

DROP TABLE IF EXISTS `SENROLLMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SENROLLMENT` (
  `ENROLLMENT_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `COMMENTS` varchar(100) DEFAULT NULL,
  `ENROLLMENT_DATE` date DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `STUDENT_ID` bigint(20) NOT NULL,
  `CLASS_ID` mediumint(9) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`ENROLLMENT_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  KEY `CLASS_ID` (`CLASS_ID`),
  KEY `CLASS_ID_2` (`CLASS_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_ENROLLMENT_1` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`),
  CONSTRAINT `FK_ENROLLMENT_2` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_SENROLLMENT_3` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_SENROLLMENT_4` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SENROLLMENT`
--

LOCK TABLES `SENROLLMENT` WRITE;
/*!40000 ALTER TABLE `SENROLLMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `SENROLLMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SESSION_HISTORY`
--

DROP TABLE IF EXISTS `SESSION_HISTORY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SESSION_HISTORY` (
  `SESSION_HISTORY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SESSION_ID` varchar(50) DEFAULT NULL,
  `USER_ID` bigint(20) DEFAULT NULL,
  `BEGIN_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `END_DATE` timestamp NULL DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `HOST_NAME` varchar(50) DEFAULT NULL,
  `HOST_IP` varchar(50) DEFAULT NULL,
  `BROWSER` varchar(250) DEFAULT NULL,
  `LANGUAGE` varchar(50) DEFAULT NULL,
  `OSUSER` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`SESSION_HISTORY_ID`),
  KEY `USER_ID` (`USER_ID`),
  CONSTRAINT `FK_SESSION_HISTORY_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=58 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SESSION_HISTORY`
--

LOCK TABLES `SESSION_HISTORY` WRITE;
/*!40000 ALTER TABLE `SESSION_HISTORY` DISABLE KEYS */;
INSERT INTO `SESSION_HISTORY` VALUES (1,'AD2870580E954FA0EA841D0EC9971E88',1,'2017-02-28 21:52:56','2017-02-28 22:23:45','2017-02-28 21:52:56','2017-02-28 22:23:45',1,'169.255.121.231','169.255.121.231','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(2,'2225CE90E176D3606BE00751D9704B32',1,'2017-03-01 02:39:32','2017-03-01 03:09:46','2017-03-01 02:39:32','2017-03-01 03:09:46',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(3,'F12913785B25070D9A7565DFFE109C4D',1,'2017-03-03 17:51:18','2017-03-03 18:22:03','2017-03-03 17:51:18','2017-03-03 18:22:03',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(4,'47D33D65874ECCE82F73C7694C1D01EA',1,'2017-03-09 19:48:46','2017-03-09 20:19:43','2017-03-09 19:48:46','2017-03-09 20:19:43',1,'41.207.182.27','41.207.182.27','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(5,'33B8F158B945224477DC4B8399D9C7E1',1,'2017-03-18 19:02:53','2017-03-18 19:33:41','2017-03-18 19:02:53','2017-03-18 19:33:41',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(6,'B4685232DF8F47712D22BB252FA40A07',1,'2017-03-18 22:15:00','2017-03-18 22:45:10','2017-03-18 22:15:00','2017-03-18 22:45:10',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(7,'AD1D400E4697CBE896AAFAF5BAA38F74',3,'2017-03-18 22:30:32','2017-03-18 23:01:10','2017-03-18 22:30:32','2017-03-18 23:01:10',3,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(8,'C540E2AEFA5D5307B24F4F69E14B40C2',2,'2017-03-18 22:34:56','2017-03-18 23:05:10','2017-03-18 22:34:56','2017-03-18 23:05:10',2,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(9,'48E1D4BF21790FBC0B360F26112440AA',4,'2017-03-18 22:35:35','2017-03-18 23:06:10','2017-03-18 22:35:35','2017-03-18 23:06:10',4,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(10,'15BA97DB9AF409C85CD0D4317D364776',1,'2017-03-18 22:36:50','2017-03-18 23:07:10','2017-03-18 22:36:50','2017-03-18 23:07:10',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(11,'04917B746F1AD83F346F70C6B2241051',1,'2017-03-19 17:57:29','2017-03-19 18:28:15','2017-03-19 17:57:29','2017-03-19 18:28:15',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(12,'188503942065812DB253C61F0AB31982',1,'2017-03-19 21:35:41','2017-03-19 22:06:16','2017-03-19 21:35:41','2017-03-19 22:06:16',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(13,'C83D011E471DC53023FB9A68B5F9AEAB',1,'2017-03-21 21:05:05','2017-03-21 21:35:28','2017-03-21 21:05:05','2017-03-21 21:35:28',1,'196.168.21.114','196.168.21.114','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(14,'BABEB8838FA1D55945F4FCECB623B5D2',1,'2017-03-22 20:27:13','2017-03-22 20:57:34','2017-03-22 20:27:13','2017-03-22 20:57:34',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(15,'1F239EF35D5C4E12191D1B4F59DAA856',24,'2017-03-23 15:30:17','2017-03-23 16:00:39','2017-03-23 15:30:17','2017-03-23 16:00:39',24,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(16,'4CAA4210D770C1E261E67944240AAD69',24,'2017-03-23 15:30:48','2017-03-23 16:01:39','2017-03-23 15:30:48','2017-03-23 16:01:39',24,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(17,'1AF7D97D793B5BC913CCAC74C322EC15',1,'2017-03-23 15:41:06','2017-03-23 16:11:39','2017-03-23 15:41:06','2017-03-23 16:11:39',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(18,'D6C42E047CCAA285AAD6C3A27A36A8FC',1,'2017-03-24 14:31:24','2017-03-24 15:01:45','2017-03-24 14:31:24','2017-03-24 15:01:45',1,'107.18.23.40','107.18.23.40','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(19,'D63D5826F9A5EAC048E537ECA39E53FC',1,'2017-03-24 14:34:01','2017-03-24 15:04:45','2017-03-24 14:34:01','2017-03-24 15:04:45',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(20,'046B5C7BD21B1E34CCE0C3FA013E5DBB',1,'2017-03-24 14:34:11','2017-03-24 15:04:45','2017-03-24 14:34:11','2017-03-24 15:04:45',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(21,'ECAFCAF4BCFCB0C86F3769C523064324',1,'2017-03-24 14:34:39','2017-03-24 15:04:45','2017-03-24 14:34:39','2017-03-24 15:04:45',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(22,'8435A590C6261CD4D24AFD98517B4932',1,'2017-03-24 14:40:58','2017-03-24 15:11:45','2017-03-24 14:40:58','2017-03-24 15:11:45',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(23,'44C7892B65C621C26EE9C06EE08DAA5B',1,'2017-03-24 16:20:14','2017-03-24 16:50:46','2017-03-24 16:20:14','2017-03-24 16:50:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(24,'9B91793EE9E3CA6F0C1972EF4C45AAF4',1,'2017-03-24 17:02:48','2017-03-24 17:33:46','2017-03-24 17:02:48','2017-03-24 17:33:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; WOW64; rv:52.0) Gecko/20100101 Firefox/52.0','vps25803.inmotionhosting.com',NULL),(25,'59D325DAF177CFB6587ECCCC4B6A9D36',1,'2017-03-24 17:03:53','2017-03-24 17:34:46','2017-03-24 17:03:53','2017-03-24 17:34:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; WOW64; rv:52.0) Gecko/20100101 Firefox/52.0','vps25803.inmotionhosting.com',NULL),(26,'6987B90EBB7E2CACCAD729E6F463FA5E',1,'2017-03-24 17:26:26','2017-03-24 17:56:46','2017-03-24 17:26:26','2017-03-24 17:56:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(27,'79B26C82818486271199B631329F7612',1,'2017-03-24 17:32:35','2017-03-24 18:02:46','2017-03-24 17:32:35','2017-03-24 18:02:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(28,'8F1C34E29A13C51360BE22C176E0BA16',1,'2017-03-24 17:32:47','2017-03-24 18:03:46','2017-03-24 17:32:47','2017-03-24 18:03:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(29,'DE00143BE5B75AFC8AB15345462157B7',1,'2017-03-24 17:35:17','2017-03-24 18:05:46','2017-03-24 17:35:17','2017-03-24 18:05:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(30,'C185BD3A5FCB6BBE9E3002DE9BDEA87D',1,'2017-03-24 17:35:51','2017-03-24 18:06:46','2017-03-24 17:35:51','2017-03-24 18:06:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(31,'56D8AE701CB2C708AA9BECD341C55A83',1,'2017-03-24 17:39:29','2017-03-24 18:09:46','2017-03-24 17:39:29','2017-03-24 18:09:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(32,'867DF3ADAEE38724875B7A79F5174894',1,'2017-03-24 17:39:54','2017-03-24 18:10:46','2017-03-24 17:39:54','2017-03-24 18:10:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(33,'CBB30EA7AFF60903996D3A1C58D54E36',1,'2017-03-24 17:48:56','2017-03-24 18:19:46','2017-03-24 17:48:56','2017-03-24 18:19:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; rv:28.0) Gecko/20100101 Firefox/28.0','vps25803.inmotionhosting.com',NULL),(34,'9AA44BF5613A329923AE0985002BBAD3',1,'2017-03-24 18:01:45','2017-03-24 18:31:46','2017-03-24 18:01:45','2017-03-24 18:31:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(35,'190998851DC2109C6ABBF22D168C3CD0',1,'2017-03-24 18:01:46','2017-03-24 18:31:46','2017-03-24 18:01:46','2017-03-24 18:31:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(36,'957D0575DA021ACBE9B80283278BBB02',1,'2017-03-24 18:05:13','2017-03-24 18:35:46','2017-03-24 18:05:13','2017-03-24 18:35:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(37,'255FC83BFD5D1FEFD645B8E2E8E4BCE4',1,'2017-03-24 18:18:47','2017-03-24 18:49:46','2017-03-24 18:18:47','2017-03-24 18:49:46',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(38,'91D320FE58A79DDFABC6A48CE5A6D88F',1,'2017-03-24 18:26:22','2017-03-24 18:56:47','2017-03-24 18:26:22','2017-03-24 18:56:47',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(39,'2FCABEA0036A666D7AEB2D2C802F05CC',1,'2017-03-24 18:29:08','2017-03-24 18:59:47','2017-03-24 18:29:08','2017-03-24 18:59:47',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(40,'E4C15047C2FA1A20EFECC04B79098B9A',1,'2017-03-25 16:08:41','2017-03-25 16:39:40','2017-03-25 16:08:41','2017-03-25 16:39:40',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64; rv:35.0) Gecko/20100101 Firefox/35.0','vps25803.inmotionhosting.com',NULL),(41,'A3B037B55C659098355A0100888A6ED3',1,'2017-03-26 00:22:39','2017-03-26 00:52:42','2017-03-26 00:22:39','2017-03-26 00:52:42',1,'107.18.23.40','107.18.23.40','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(42,'361DF9502BC2C5760C28DC70C306624E',1,'2017-03-26 04:57:29','2017-03-26 05:27:43','2017-03-26 04:57:29','2017-03-26 05:27:43',1,'107.18.23.40','107.18.23.40','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(43,'8EC10E339B1CFAC93C637D2646191820',1,'2017-03-29 08:57:31','2017-03-29 09:28:02','2017-03-29 08:57:31','2017-03-29 09:28:02',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64; rv:35.0) Gecko/20100101 Firefox/35.0','vps25803.inmotionhosting.com',NULL),(44,'6F126B842EB70C41A275F4BF569BAD2B',25,'2017-03-29 08:57:34','2017-03-29 09:28:03','2017-03-29 08:57:34','2017-03-29 09:28:03',25,'80.248.74.128','80.248.74.128','Mozilla/5.0 (Windows NT 6.2; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/47.0.2526.106 Safari/537.36','vps25803.inmotionhosting.com',NULL),(45,'D31724E3AB94FB9657DCB09598483760',1,'2017-03-31 08:36:33','2017-03-31 09:07:15','2017-03-31 08:36:33','2017-03-31 09:07:15',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(46,'BDE028A7CA0ADA0EEBCDEF0D875CC514',1,'2017-04-02 04:16:26','2017-04-02 04:46:27','2017-04-02 04:16:26','2017-04-02 04:46:27',1,'107.18.23.43','107.18.23.43','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(47,'5BF8B94707729D3CF55E65859E9605BC',1,'2017-04-02 21:46:09','2017-04-02 22:16:32','2017-04-02 21:46:09','2017-04-02 22:16:32',1,'41.158.178.21','41.158.178.21','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(48,'383BC032754B0599D6DCAF358C263D20',1,'2017-04-02 21:49:12','2017-04-02 22:19:32','2017-04-02 21:49:12','2017-04-02 22:19:32',1,'41.158.178.21','41.158.178.21','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(49,'0D3144D09F037074E4C30791944EAD31',1,'2017-04-02 21:53:52','2017-04-02 22:24:32','2017-04-02 21:53:52','2017-04-02 22:24:32',1,'41.158.178.21','41.158.178.21','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36','vps25803.inmotionhosting.com',NULL),(50,'AD3C2F5D08B4C523BCC36FC7B3B90D90',1,'2017-04-03 15:08:31','2017-04-03 15:38:37','2017-04-03 15:08:31','2017-04-03 15:38:37',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.1; WOW64; rv:47.0) Gecko/20100101 Firefox/47.0','vps25803.inmotionhosting.com',NULL),(51,'C12648F8246180356073973261F0F469',1,'2017-04-03 15:08:45','2017-04-03 15:39:37','2017-04-03 15:08:45','2017-04-03 15:39:37',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.1; WOW64; rv:47.0) Gecko/20100101 Firefox/47.0','vps25803.inmotionhosting.com',NULL),(52,'D009F1E9BD1F9E0DF12231324CED5E75',1,'2017-04-03 15:10:56','2017-04-03 15:41:37','2017-04-03 15:10:56','2017-04-03 15:41:37',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(53,'1B55311301BA77D5C26E6E6AE2ED1F68',1,'2017-04-03 15:13:56','2017-04-03 16:09:38','2017-04-03 15:13:56','2017-04-03 16:09:38',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Trident/7.0; rv:11.0) like Gecko','vps25803.inmotionhosting.com',NULL),(54,'D62A46EBEA49DF04FAF97292BD4C587E',1,'2017-04-03 15:30:30','2017-04-03 16:00:37','2017-04-03 15:30:30','2017-04-03 16:00:37',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(55,'75954CB4C5C9A6DB8DF8BCBD0C4BFA3C',1,'2017-04-03 16:18:05','2017-04-03 16:48:38','2017-04-03 16:18:05','2017-04-03 16:48:38',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3) AppleWebKit/537.36 (KHTML, like Gecko) Maxthon/4.4.3.1000 Chrome/30.0.1599.101 Safari/537.36','vps25803.inmotionhosting.com',NULL),(56,'FD5C41214801CD32061FD43FB79C0A27',25,'2017-04-07 10:40:54','2017-04-07 11:11:02','2017-04-07 10:40:54','2017-04-07 11:11:02',25,'80.248.74.128','80.248.74.128','Mozilla/5.0 (Windows NT 6.2; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/57.0.2987.133 Safari/537.36','vps25803.inmotionhosting.com',NULL),(57,'FA4ED85AE143395FFE30F427B533C289',25,'2017-04-07 10:41:08','2017-04-07 11:12:02','2017-04-07 10:41:08','2017-04-07 11:12:02',25,'80.248.74.128','80.248.74.128','Mozilla/5.0 (Windows NT 6.2; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/57.0.2987.133 Safari/537.36','vps25803.inmotionhosting.com',NULL);
/*!40000 ALTER TABLE `SESSION_HISTORY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SPONSOR`
--

DROP TABLE IF EXISTS `SPONSOR`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SPONSOR` (
  `SPONSOR_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `DESCRIPTION` text,
  `ADDRESS` varchar(150) DEFAULT NULL,
  `PHONE` varchar(20) DEFAULT NULL,
  `EMAIL` varchar(100) DEFAULT NULL,
  `WEB_SITE` varchar(50) DEFAULT NULL,
  `CONTACT` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`SPONSOR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SPONSOR`
--

LOCK TABLES `SPONSOR` WRITE;
/*!40000 ALTER TABLE `SPONSOR` DISABLE KEYS */;
/*!40000 ALTER TABLE `SPONSOR` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `STUDENT`
--

DROP TABLE IF EXISTS `STUDENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `STUDENT` (
  `STUDENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `MATRICULE` varchar(10) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `USER_ID` bigint(20) NOT NULL,
  `STATUS` tinyint(4) DEFAULT NULL COMMENT 'ACTIVE/INACTIVE: 0=INACTIVE, 1=ACTIVE, 2=TEMPORARY (ONLINE REGISTRATION)',
  `ENROLLMENT_ID` mediumint(9) DEFAULT NULL,
  `ALLERGY` text,
  `REGISTRATION_DATE` date DEFAULT NULL,
  `FATHER_ID` bigint(20) DEFAULT NULL,
  `MOTHER_ID` bigint(20) DEFAULT NULL,
  `TUTOR_ID` bigint(20) DEFAULT NULL,
  `FATHER_STATUS` tinyint(4) DEFAULT '0',
  `MOTHER_STATUS` tinyint(4) DEFAULT '0',
  `TUTOR_STATUS` tinyint(4) DEFAULT '0',
  PRIMARY KEY (`STUDENT_ID`),
  UNIQUE KEY `UNIQUE_STUDENT` (`MATRICULE`),
  KEY `USER_ID` (`USER_ID`),
  CONSTRAINT `FK_STUDENT_3` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `STUDENT`
--

LOCK TABLES `STUDENT` WRITE;
/*!40000 ALTER TABLE `STUDENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `STUDENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `STUDENT_COURSE`
--

DROP TABLE IF EXISTS `STUDENT_COURSE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `STUDENT_COURSE` (
  `STUDENT_COURSE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_ID` bigint(20) NOT NULL,
  `COURSE_ID` mediumint(9) NOT NULL,
  `ENROLLMENT_DATE` date DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`STUDENT_COURSE_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  KEY `COURSE_ID` (`COURSE_ID`),
  CONSTRAINT `FK_STUDENT_COURSE_1` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`),
  CONSTRAINT `FK_STUDENT_COURSE_2` FOREIGN KEY (`COURSE_ID`) REFERENCES `COURSE` (`COURSE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `STUDENT_COURSE`
--

LOCK TABLES `STUDENT_COURSE` WRITE;
/*!40000 ALTER TABLE `STUDENT_COURSE` DISABLE KEYS */;
/*!40000 ALTER TABLE `STUDENT_COURSE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `STUDENT_TUITION`
--

DROP TABLE IF EXISTS `STUDENT_TUITION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `STUDENT_TUITION` (
  `STUDENT_TUITION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TUITION_ID` bigint(20) NOT NULL,
  `STUDENT_ID` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`STUDENT_TUITION_ID`),
  KEY `TUITION_ID` (`TUITION_ID`),
  KEY `STUDENT_ID` (`STUDENT_ID`),
  CONSTRAINT `FK_STUDENT_TUITION_1` FOREIGN KEY (`TUITION_ID`) REFERENCES `TUITION` (`TUITION_ID`),
  CONSTRAINT `FK_STUDENT_TUITION_2` FOREIGN KEY (`STUDENT_ID`) REFERENCES `STUDENT` (`STUDENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `STUDENT_TUITION`
--

LOCK TABLES `STUDENT_TUITION` WRITE;
/*!40000 ALTER TABLE `STUDENT_TUITION` DISABLE KEYS */;
/*!40000 ALTER TABLE `STUDENT_TUITION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `SUBJECT`
--

DROP TABLE IF EXISTS `SUBJECT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `SUBJECT` (
  `SUBJECT_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(100) NOT NULL,
  `DESCRIPTION` text,
  `PIC` varchar(50) DEFAULT 'subject.jpg',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `CODE` varchar(15) NOT NULL,
  `DURATION` tinyint(4) DEFAULT NULL,
  `EXAM` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`SUBJECT_ID`),
  UNIQUE KEY `UNIQUE_SUBJECT` (`CODE`)
) ENGINE=InnoDB AUTO_INCREMENT=150 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SUBJECT`
--

LOCK TABLES `SUBJECT` WRITE;
/*!40000 ALTER TABLE `SUBJECT` DISABLE KEYS */;
INSERT INTO `SUBJECT` VALUES (1,'Mathématiques II','<p>Méthodes de démonstration directe et indirecte, théorie de l\'ensemble, séquences, induction mathématique, récursion, énoncés quantifiés, relations et fonctions, complexité.</p>',NULL,'2017-01-08 04:06:25','2017-03-24 19:49:35',1,'MAT 141',NULL,NULL),(2,'Cryptographie','<p>Ce cours est une introduction à la science et l\'histoire de l\'écriture secrète (cryptographie) et comment les codes et les chiffres peuvent être brisés (cryptanalysis). Dans les contextes historiques, nous rencontrerons les principales idées et méthodes conçues pour sécuriser les canaux de communication. Les thèmes possibles sont: les chiffres de substitution, les chiffres de transposition, le chiffrement de Vigenere, les méthodes statistiques en cryptanalyse, la cryptographie à clé publique et la cryptographie quantique</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:02:59',1,'CSC 233',NULL,NULL),(3,'Introduction aux Bases de Données','<p>Ce cours présente aux étudiants la conception, la mise en œuvre et l\'utilisation des bases de données de bureau. Les principaux thèmes abordés sont : la modélisation à l\'aide de diagrammes ER, la création et la maintenance d\'une base de données à l\'aide d\'une application PC, la composition et l\'utilisation de requêtes dans Structured Query Language, la création et la personnalisation de formulaires et de rapports et l\'intégration de bases de données avec d\'autres sources de données et d\'applications.&nbsp;</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 16:58:34',1,'IT 240',NULL,NULL),(4,'Introduction aux Réseaux & à la Sécurité Informatique (Cisco ICND1)','<p class=\"ql-align-justify\">Ce cours présente les technologies de réseautage et de sécurité requises pour construire et entretenir un réseau domestique ou de petite entreprise. Les thèmes de réseautage comprendront la configuration du logiciel d\'application client / serveur, la connectivité réseau (câblage, configuration du commutateur et du routeur), l\'adressage IP de base, la traduction d\'adresses réseau et les options pour les services publics d\'accès Internet. Les sujets de sécurité comprendront les menaces et les réponses typiques, les pare-feux, le durcissement de l\'hôte, la gestion des mots de passe et les réseaux privés virtuels (VPN). Le cours a une composante de laboratoire où les étudiants appliquent des technologies câblées et sans fil pour concevoir et administrer un petit réseau avec diverses applications.</p><p class=\"ql-align-justify\">Après avoir terminé ce cours, les étudiants seront en mesure de :</p><ul><li class=\"ql-align-justify\">Comprendre les sujets et les concepts fondamentaux de réseautage;</li><li class=\"ql-align-justify\">Analyser et maintenir les réseaux locaux;</li><li class=\"ql-align-justify\">Planifiez les affectations d\'adresses IP via le sous-réseau;</li><li class=\"ql-align-justify\">Discuter de divers types d\'attaques de sécurité et comment les atténuer;</li><li class=\"ql-align-justify\">Comprendre comment sécuriser un réseau contre les attaques courantes;</li><li class=\"ql-align-justify\">Utilisez des outils tels que Wireshark pour analyser le trafic réseau.</li></ul>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:19:10',1,'IT 263',NULL,NULL),(5,'Mathématiques I','<p>Combinatoire, théorie des graphes, logique propositionnelle, énoncés quantifiés isolément, connaissance opérationnelle de la théorie des ensembles, fonctions, systèmes numériques, méthodes de démonstration directe et indirecte.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:44:09',1,'MAT 140',NULL,NULL),(6,'Algorithmes & Programmation Structurée I','<p><span style=\"color: black; background-color: white;\">Une introduction à la résolution de problèmes, algorithmes et à la programmation structurée utilisant un langage de programmation de niveau avancé. Le cours se concentrera sur les compétences nécessaires au développement d\'algorithmes et à l\'écriture des programmes et leur débogage. Les élèves apprendront comment et quand utiliser les boucles, les conditions et les abstractions fonctionnelles dans le contexte de problèmes posés par des applications en production.</span></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:45:30',1,'CSC 241',NULL,NULL),(7,'Programmation en Python','<p>Un cours accéléré couvrant les éléments essentiels de la programmation, axé sur la résolution de problèmes, la programmation structurée et la conception d\'algorithmes. Les concepts abordés comprennent les types de collection, les structures conditionnelles et itératives, les fonctions, les entrées / sorties de fichiers, les exceptions, les espaces de noms, la récursivité et la programmation client Internet.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:54:51',1,'CSC 243',NULL,NULL),(8,'Anglais Technique et Générale','<p>ANGLAIS TECHNIQUE ET GÉNÉRALE</p>','subject.jpg','2017-01-08 04:06:25','2017-01-09 10:10:36',1,'ATG 001',NULL,NULL),(9,'Techniques de Communication','<p>TECHNIQUE DE COMMUNICATION</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:02:43',1,'TDC 002',NULL,NULL),(10,'Structure des Données avec Java I','<p class=\"ql-align-justify\">Il s\'agit du premier cours d\'une séquence de deux ordres sur les structures de données utilisant Java. Le cours présente la programmation Java de base, examine la récursivité, introduit les notations asymptotiques et se concentre principalement sur les structures de données linéaires, y compris les tableaux, les listes liées et leurs variantes, les piles et les files d\'attente et les structures de données supportant les opérations de groupes disjoints. La mise en œuvre des opérations de base sur chaque structure de données est discutée et analysée en termes d\'efficacité. Les applications couvertes mettent en évidence et exploitent les caractéristiques uniques des structures de données, et mettent l\'accent sur la résolution de problèmes et la réflexion récursive.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:12:31',1,'CSC 300',NULL,NULL),(11,'Structure des Données avec Java II','<p>Il s\'agit du premier cours d\'une séquence de deux ordres sur les structures de données utilisant Java. Le cours présente la programmation Java de base, examine la récursivité, introduit les notations asymptotiques et se concentre principalement sur les structures de données linéaires, y compris les tableaux, les listes liées et leurs variantes, les piles et les files d\'attente et les structures de données supportant les opérations de groupes disjoints. La mise en œuvre des opérations de base sur chaque structure de données est discutée et analysée en termes d\'efficacité. Les applications couvertes mettent en évidence et exploitent les caractéristiques uniques des structures de données, et mettent l\'accent sur la résolution de problèmes et la réflexion récursive.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:18:46',1,'CSC 301',NULL,NULL),(12,'Programmation Systèmes I','<p>Un cours sur les sujets des systèmes informatiques, axé sur la programmation et l\'architecture à la machine et leur pertinence pour la programmation d\'applications. Représentations d\'information, langage assembleur, programmation C et débogueurs, architecture processeur.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:26:49',1,'CSC 373',NULL,NULL),(13,'Programmation Systèmes II','<p>Un cours sur les sujets des systèmes informatiques, se concentrant sur les composants des systèmes d\'exploitation et leur pertinence pour la programmation d\'applications. Mise en cache, hiérarchie de mémoire, optimisation des performances, liaisons, processus, mémoire virtuelle, allocation de mémoire dynamique, E / S de niveau système.I</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:35:28',1,'CSC 374',NULL,NULL),(14,'Introduction à la Sécurité Informatique & Réseaux','<p>Ce cours portera sur les éléments fondamentaux de la sécurité informatique et de la protection de l\'information. Les chapitres peuvent inclure les politiques de sécurité, la gestion des risques, le contrôle d’accès, l’évaluation des menaces et des vulnérabilités, les méthodes communes d’attaque et de défense, les questions d’éthiques, la confidentialité, l\'intégrité et la disponibilité. (Anciennement CSC 390).</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:34:37',1,'CNS 340',NULL,NULL),(15,'Introduction aux Réseaux LAN (ICND2)','<p>Ce cours couvre les principes des technologies de réseau local (LAN), y compris les protocoles, le matériel, les logiciels et les concepts de conception des réseaux LAN. Le cours se concentrera sur les couches inférieures du modèle OSI et explorera Ethernet, pont/switch , VLANs, la sécurisation des protocoles réseau, Spanning-tree et Rapid-Spanning-tree. Le routage inter-VLAN de base sera également étudié. Le cours impliquera plusieurs exercices de laboratoire et des activités de dépannage pour aider à renforcer les concepts.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:19:36',1,'TDC 363',NULL,NULL),(16,'Technologies d’Interconnexion Réseaux (TCP/IP Protocol Suite)','<p>Une étude approfondie des technologies d\'interconnexion de réseaux, y compris les ponts et commutateurs de la couche 2, les routeurs de la couche 3 et les passerelles de la couche supérieure. Les protocoles TCP/IP seront étudiés en détail, y compris la gestion des adresses IP et les opérations de routage ainsi que les protocoles Internet associés. Les protocoles RIP et OSPF seront pris en compte. Le cours comprend le travail en laboratoire avec des analyseurs de protocoles et d’administration de routeurs.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:20:13',1,'TDC 365',NULL,NULL),(17,'Développement Personnel','<p>Ce cours permet aux étudiants d\'acquérir des&nbsp;méthodes et découvrir des outils dont ils ont besoin pour atteindre plus facilement leurs objectifs professionnels et personnels. les objectifs de ce cours sont les suivants:</p><ul><li>Apprendre à mieux vous connaître pour aller plus loin dans votre développement personnel et voir les événements s\'enchaîner les uns aux autres dans le sens de vos objectifs;</li><li>Acquérir des outils et méthodes de développement personnel pour s\'affirmer dans son environnement professionnel et&nbsp;trouver des solutions là où les autres ne voient que des problèmes;</li><li>Disposer des compétences pour aider vos collaborateurs où vos collègues à trouver en eux de nouvelles ressources pour offrir à l\'entreprise le moyen d\'accéder à de nouvelles performances;</li><li>S\'approprier des outils DEFI qui font partie intégrante de cette formation développement personnel et optimiser votre positionnement relationnel par une meilleure compréhension des autres;</li><li>Découvrir les techniques du développement personnel qui vous permettront d\'atteindre plus facilement vos objectifs et améliorer l\'image que vous avez de vous-même;</li><li>Intégrer les méthodes du développement personnel vous permettant de devenir maître de vos émotions pour mieux valoriser votre potentiel personnel et accroître votre impact professionnel;</li><li>Améliorer votre relation avec vous-même, avec les autres et créer les conditions pour vous sentir plus heureux, plus motivé, plus maître de vous et de votre vie;</li><li>Apprendre à ajuster votre mode de fonctionnement pour dégager de l\'assurance et garder en toutes circonstances votre sang-froid que donne la maîtrise de soi.</li></ul><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 16:01:18',1,'DP 003',NULL,NULL),(18,'Méthodologies de Recherche d\'Emploi','<p>MÉTHODOLOGIE DE RECHERCHE D’EMPLOI</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:39:36',1,'DP 004',NULL,NULL),(19,'Sécurité Informatique & Réseaux (CCNA Security)','<p>Etudier les principes fondamentaux de conception et de la mise en œuvre de la sécurité des réseaux. Examen des composants utilisés dans une infrastructure de sécurité d\'entreprise, notamment des routeurs, des pare-feux, des outils d\'audit et d\'évaluation de la sécurité, des réseaux privés virtuels (VPN) et des systèmes de détection d\'intrusion (IDS). L\'intégration des différents composants sera étudiée en détail, y compris l\'adressage IP, la translation d\'adresse réseau (NAT), la conception des ensembles de règles de pare-feu et l’amélioration des performances. Le cours comprend des travaux de laboratoire avec des routeurs, des pare-feu, des réseaux privés virtuels et des outils d\'évaluation de la sécurité.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 21:49:56',1,'TDC 377',NULL,NULL),(20,'Conception et Implémentation d’un Réseau Sécurisé','<p>Conception et mise en œuvre de l\'infrastructure de sécurité des télécommunications et des réseaux. Cette classe de laboratoire comprend la configuration d\'un environnement d\'infrastructure réseau réaliste utilisant des ponts, des routeurs, des commutateurs 2/3 et des serveurs. Mise en œuvre d\'infrastructure de routage avancée en utilisant OSPF, RIPv2, EIGRP, BGP, multi-homed BGP configurations et IGP / EGP redistribution. L\'infrastructure réseau se durcit à l\'aide de routeurs et de commutateurs.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:39:17',1,'TDC 379',NULL,NULL),(21,'Cyber Criminalité','<p>Introduction aux thèmes de la criminalistique informatique, des délits informatiques, de la réponse aux incidents de sécurité, de l\'enquête et des poursuites en matière de cybercriminalité. Les étudiants apprendront comment une organisation peut configurer une équipe d\'intervention en matière de sécurité, se préparer aux incidents de sécurité et gérer ces incidents.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:40:25',1,'CNS 320',NULL,NULL),(22,'Techniques de Sécurisation des Postes de Travail','<p>Principes de sécurité basés sur l\'hôte. Examen des méthodes de sécurité utilisées pour assurer la confidentialité, l\'intégrité et la disponibilité des informations stockées sur un hôte. Le cours couvrira la configuration du système d\'exploitation, le contrôle d\'accès, l\'anti-malware, la sécurité des applications face au public, la détection et la prévention des intrusions basées sur l\'hôte, les pare-feux basés sur l\'hôte , l\'audit et la conformité. Le cours inclut des travaux de laboratoire avec les systèmes d\'exploitation Linux et Windows.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:36:37',1,'CNS 378',NULL,NULL),(23,'Méthodologies de Recherche d\'Emploi','<p>METHODOLOGIE DE RECHERCHE D’EMPLOI</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:54:13',1,'MDR 005',NULL,NULL),(24,'Conduite et Evaluation des Projets','<p>CONDUITE ET EVALUATION DE PROJETS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:55:06',1,'CEP 006',NULL,NULL),(25,'Introduction à la Comptabilité I','<p>L’objectif de ce cours est de présenter les mécanismes de base de la comptabilité générale (CG). Elle permet aux étudiants d’acquérir un niveau raisonnable de connaissances concernant la démarche et le raisonnement comptables, pour avoir une vision d’ensemble de la CG et pour apprécier correctement l’intérêt et les limites des documents qu’elle produit.I</p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 15:56:40',1,'ACC 101',NULL,NULL),(26,'Finances pour Managers Non-Financiers','<p>Comprendre le système bancaire de la zone UEMOA et être en mesure de le comparer aux systèmes régionaux ou sous régionaux ;</p><p>Maîtriser l’organisation et le fonctionnement des institutions bancaires ;</p><p>Maîtriser les techniques et opérations bancaires ;</p><p>Elaborer des informations financières comptables et proposer le budget de l’entreprise.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 16:00:51',1,'FIN 290',NULL,NULL),(27,'Aspects Légaux, Ethiques et Sociaux en Sécurité de l’Information','<p>Ce cours est conçu pour familiariser les étudiants avec l\'électronique, la sécurité et l\'éthique. Les étudiants acquerront une compréhension de l\'éthique de l\'information, des cyber-lois existantes et émergentes, des questions de responsabilité organisationnelle et exploreront plusieurs codes d\'éthique. Les étudiants apprendront des questions de sécurité réelles et potentielles, des mesures qui peuvent être prises pour créer des environnements de confiance, comment évaluer les forces et les faiblesses de l\'environnement des ressources d\'information d\'une entreprise et les problèmes de gestion des risques et de faisabilité opérationnelle.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 16:41:22',1,'CNS 228',NULL,NULL),(28,'Techniques de Communication et de Présentation','<p>Ce cours permet d’acquérir des techniques de communication orale pour améliorer son élocution et développer sa confiance. Les apprentissages visent surtout une préparation adéquate et l’acquisition de techniques éprouvées de présentation orale dans des communications improvisées ou préparées de genre divers. L’étudiant évalue les présentations des autres et intègre les technologies de l’information et de la communication dans son travail.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-27 07:19:36',1,'ORGC 201',NULL,NULL),(29,'Sécurisation des Systèmes d’Information I','<p>Ce cours exige que les étudiants appliquent les méthodes et processus d\'ingénierie de la sécurité des systèmes d\'information pour concevoir, documenter et implémenter des infrastructures de sécurité complètes dans des scénarios réalistes. Les étudiants travailleront en équipe tout au long du cycle de vie d\'un projet d\'infrastructure de sécurité, de la découverte des besoins, de l\'évaluation des menaces, de la conception de l\'architecture, de la mise en œuvre, de l\'évaluation de l\'efficacité et de l\'audit. Le cours est conçu pour s\'étendre sur deux trimestres. Durant le premier trimestre, les étudiants apprendront le processus d\'ingénierie de la sécurité des systèmes d\'information et effectueront l\'identification des biens, l\'évaluation des menaces et la spécification des exigences du système.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 16:47:19',1,'CNS 394',NULL,NULL),(30,'Sécurisation des Systèmes d’Information II','<p>Ce cours principal de conception de projet exige que les étudiants appliquent des méthodes et des processus d\'ingénierie de la sécurité des systèmes d\'information pour effectuer la conception et la mise en œuvre des infrastructures de sécurité des systèmes d\'information. Les impacts humains et sociologiques de la sécurité de l\'information seront étudiés avec un accent particulier sur les questions de confidentialité, l\'utilisation éthique des outils de sécurité et les différences culturelles et juridiques qui existent dans un monde globalement connecté mais diversifié.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-25 16:54:42',1,'CNS 395',NULL,NULL),(31,'Introduction au Développement Web','<p>Une introduction à l\'Internet, au World Wide Web et au développement Web pour les étudiants ayant un fort intérêt pour la technologie. Les élèves créeront des pages Web interactives en écrivant HTML et CSS et en programmant en JavaScript. Les rubriques incluent les origines du Web, les rôles et les opérations des navigateurs Web et des serveurs Web, l\'interaction avec les applications Web via des formulaires et l\'utilisation de feuilles de style pour séparer la structure du document et la mise en forme des documents.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:43:04',1,'IT 130',NULL,NULL),(32,'Développement Web I','<p class=\"ql-align-justify\">Introduction au développement web basé sur le framework. Les étudiants créent des sites Web interactifs et dynamiques en utilisant une architecture Web commune et un accès à la base de données par objets. La programmation pour le développement Web comprend des structures de contrôle, des objets, des fonctions et l\'utilisation de types de données composites.</p><p class=\"ql-align-justify\">En utilisant Ruby et Ruby on Rails, les étudiants de cette classe concevront et développeront des applications Web dynamiques. Les compétences de base en programmation, en base de données et en conception Web sont revues et développées au besoin. En tant que projet final, les étudiants créent une application Web soutenue par une base de données qui prend en charge la connexion utilisateur et permet aux utilisateurs de publier du contenu.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:08:52',1,'IT 231',NULL,NULL),(33,'Introduction au Développement des Applications','<p class=\"ql-align-justify\">Introduction au développement d\'applications et à la résolution de problèmes. Concepts de base de la programmation, y compris les structures de contrôle, les fonctions d\'E/S et la programmation par objet. Les projets comprennent des applications à petite échelle utilisant des services Web, le traitement de fichiers, des bases de données et des logiciels d\'application.</p><p class=\"ql-align-justify\">L\'objectif principal de ce cours est de fournir une compréhension générale de la programmation et de l\'informatique en développant des scripts élémentaires. Les objectifs spécifiques comprennent l\'écriture de scripts avec les éléments suivants:</p><ul><li class=\"ql-align-justify\">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Expressions et instructions d’assignation avec divers types de données</li><li class=\"ql-align-justify\">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Les instructions de contrôle y compris les instructions conditionnelles (si les déclarations) et boucles</li><li class=\"ql-align-justify\"> &nbsp;&nbsp;&nbsp;&nbsp; Tableaux et itérateurs</li><li class=\"ql-align-justify\">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Définition de méthodes simples</li><li class=\"ql-align-justify\">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Définition et utilisation des classes</li></ul>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:35:06',1,'IT 211',NULL,NULL),(34,'Développement Web II','<p>Développement web basé sur un framework intermédiaire. Les étudiants conçoivent et développent des applications Web prenant en charge le réseau social, le partage de contenu et la fonctionnalité pour les besoins des entreprises et des organisations. Les concepts Web comprennent AJAX, mise en cache côté serveur, menaces de sécurité. Application de concepts orientés objet.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-29 09:05:02',1,'IT 232',NULL,NULL),(35,'Programmation Orientée Objet avec Ruby','<p>Introduction à la programmation orientée objet. Les étudiants utiliseront la programmation orientée objet pour intégrer des systèmes et des applications sur de multiples plateformes, développer et comprendre les applications distribuées de base et leur mode de communication. </p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:23:01',1,'IT 212',NULL,NULL),(36,'Technologies Avancées de Développement d’Applications','<p class=\"ql-align-justify\">Développement d\'applications complexes grâce à l\'utilisation d\'API. Sélection appropriée de structures de données communes (tables de hachage, arbres, piles, files d\'attente, réseaux) et modèles de conception à utiliser dans le développement de l\'API.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:39:50',1,'IT 313',NULL,NULL),(37,'Techniques d\'Analyse et de Conception','<p>Ce cours présente une approche structurée de l\'analyse et de la conception d\'un système d\'information pour une entreprise. Le cycle de vie du développement des systèmes sera défini et décrit. Des descriptions de processus, l\'analyse des utilisateurs et des tâches pour le développement d\'interface, le prototypage, le flux de données et le diagramming relation d\'entité seront présentés. Des études de cas qui favorisent les habiletés de pensée critique fournissent le contexte de ces techniques.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:59:10',1,'IS 215',NULL,NULL),(38,'Introduction à l’Interaction Homme-Machine','<p class=\"ql-align-justify\">Ce cours familiarise les étudiants avec le processus de développement de l\'interface utilisateur, y compris l\'analyse des utilisateurs et des tâches, la conception des interactions, le prototypage et l\'évaluation. Les étudiants étudient la perception humaine, la cognition et les capacités motrices en ce qui concerne la conception de systèmes interactifs. Dans une série de projets, les étudiants conçoivent et révisent des prototypes lorsqu\'ils appliquent un processus de conception centrée sur l\'utilisateur. Les thèmes soulignés comprennent les profils utilisateur, l\'architecture de l\'information et les tests d\'utilisabilité. Les étudiants fournissent une analyse écrite de leurs recherches et processus.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:41:24',1,'ISM 210',NULL,NULL),(39,'Projet de Développement Web','<p class=\"ql-align-justify\">Introduction aux formes, attentes et conventions de l\'écriture au niveau collégial. L\'accent est mis sur l\'analyse de l\'auditoire, la position rhétorique et la nature du processus de composition.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:42:59',1,'IT 278',NULL,NULL),(40,'Probabilités & Méthodes Statistiques (Probabilité & Statistiques Descriptives)','<p>Application de concepts et de techniques statistiques à une variété de problèmes dans les secteurs de TI et d\'autres disciplines, en utilisant un paquet statistique pour l\'analyse de données simple. Les sujets du cours comprennent les statistiques descriptives, les règles de probabilité élémentaires, l\'échantillonnage, les distributions, les intervalles de confiance, la corrélation, la régression et les tests d\'hypothèse.</p><p>Les objectifs de ce cours sont les suivants:</p><ul><li>À développer une compréhension des concepts de base de probabilité et de statistiques;</li><li>Aider les élèves à être informés et critiques lecteurs des arguments quantitatifs;</li><li>À fournir des compétences suffisantes pour appliquer des techniques statistiques simples à l\'aide d\'un ordinateur;</li><li>Pour apprécier le rôle de la statistique dans la recherche empirique et l\'étude scientifique;</li><li>Pour acquérir des compétences flexibles de résolution de problèmes applicables à des paramètres statistiques peu familiers.</li></ul>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:41:18',1,'IT 223',NULL,NULL),(44,'Concepts Fondamentaux sur les Systèmes d’Exploitation','<p>Présentation des concepts de simultanéité, de gestion de la mémoire et de système de fichiers pour les systèmes d\'exploitation et les serveurs Web. Application des concepts à l\'administration du système. Études de cas de systèmes d\'exploitation courants. Opérations du serveur Web. La virtualisation.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:52:50',1,'IT 373',NULL,NULL),(45,'Système de Gestion de Contenu','<p>Conception et utilisation de systèmes de gestion de contenu (CMS) pour gérer les médias numériques non structurés dans toute l\'entreprise, simplifier la publication de contenu Web et localiser et lier des contenus à n\'importe quel niveau d\'une organisation. Les discussions porteront principalement sur les utilisateurs clés, leurs rôles et responsabilités, leur flux de travail collaboratif et leurs versions. Les élèves se familiariseront avec les SGC disponibles, conçoivent un site Web axé sur les bases de données, axé sur la séparation de la couche sémantique du contenu de sa mise en page et mettent en œuvre un système utilisant une variété de logiciels libres.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 21:53:43',1,'IT 320',NULL,NULL),(47,'Projet en informatique de gestion','<p>SOFTWARE PROJECT MANAGEMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-09 18:26:10',1,'IS 372',NULL,NULL),(48,'Conception des Interfaces pour les Systèmes Interactifs','<p>Développement d\'interface utilisateur graphique pour les applications Web et de bureau. Contrôles utilisateur événementiels. Le développement implique l\'utilisation d\'un environnement de développement intégré visuel (IDE).</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:06:37',1,'IT 330',NULL,NULL),(49,'Projet de Développement Web I','<p>Il s\'agit du premier cours d\'une séquence bi-trimestrielle (hiver / printemps) pour les élèves du MDP qui satisfait à la fois à l\'exigence de Capstone de l\'année d\'études supérieures et à la condition d\'apprentissage expérientiel de la première année. Le deuxième trimestre sera IT 395. Vous gagnerez quatre heures de quart de crédit pour chaque trimestre pour un total de huit heures quart de crédit. Vous devez remplir les deux trimestres pour recevoir un crédit. Nous travaillons avec un organisme de services communautaires, choisi avec l\'aide du Steans Centre for Community-Based Service Learning. À titre de cours d\'apprentissage axé sur la communauté, les élèves auront l\'occasion d\'évaluer les besoins des collectivités urbaines en matière de technologie et d\'utiliser des méthodes et des stratégies de résolution de problèmes pour faire une différence substantielle dans un groupe communautaire urbain. site Internet.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:16:20',1,'IT 394',NULL,NULL),(50,'Projet de Développement Web II','<p>Il s\'agit de la suite de l\'IT 394. IT 394 et IT 395 doivent être considérés comme une séquence en deux trimestres consécutifs.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:17:24',1,'IT 395',NULL,NULL),(52,'Algorithmes & Programmation Structurée II','<p>Un cours intermédiaire sur la résolution de problèmes, les algorithmes et la programmation. Les compétences en programmation sont encore renforcées par des affectations de programmation plus complexes et plus vastes. Les assignations seront également utilisées pour introduire différentes zones d\'informatique (par exemple, une application Client / Serveur pour la zone Distributed Systems). Les classes et la programmation orientée objet sont motivées et introduites.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:07:34',1,'CSC 242',NULL,NULL),(53,'Conception et Analyse des Algorithmes','<p>Une introduction à la résolution de problèmes, des algorithmes et la programmation structurée utilisant un langage de programmation de niveau supérieur. Le cours se concentrera sur les connaissances pour développer des algorithmes et pour écrire et déboguer des programmes. Les étudiants apprendront comment et quand utiliser les boucles, les conditionnels et les abstractions fonctionnelles dans le contexte de problèmes motivés par des applications réelles.</p><p><br></p><p><br></p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 19:36:18',1,'CSC 321',NULL,NULL),(54,'Concept des Langages de Programmation','<p>Syntaxe des langages de programmation: expressions régulières, automates finis, grammaires sans contexte, analyse. Scoping, liaison, passage des paramètres, traitement des exceptions. Langages de programmation déclaratifs. Typage, polymorphisme.&nbsp;</p><p>Systèmes d\'exécution: chargement dynamique, vérification des codes d\'octets, gestionnaires de sécurité.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 20:47:35',1,'CSC 347',NULL,NULL),(55,'Optimisé C++','<p>OPTIMIZED C++</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:08:24',1,'CSC 361',NULL,NULL),(57,'Techniques d’expressions écrites','<p>Dans ce cours, les étudiants apprendront à communiquer et à interpréter des informations spécialisées pour une utilisation pratique. Le cours met en évidence les objectifs orientés vers l\'action de l’écriture technique et l\'importance de communiquer avec précision les informations aux utilisateurs. Le cours donne un aperçu des questions clés liées à l’écriture technique, telles que la convivialité, l\'analyse d\'audience, la conception de pages et d\'écrans, la collaboration efficace avec les pairs, l\'interprétation et la présentation des données, l\'écriture claire et convaincante. Les élèves apprennent à écrire, à réviser et à présenter des genres communs d\'écriture technique tels que des instructions, des tutoriels, des manuels, des rapports, des descriptions de produits / processus, des propositions et des présentations orales.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:12:03',1,'WRD 204',NULL,NULL),(58,'Développement des Graphiques Informatique II','<p>COMPUTER GRAPHICS DEVELOPMENT II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:23:56',1,'GPH 329',NULL,NULL),(59,'Géométrie 3D Appliquée','<p>APPLIED 3D GEOMETRY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:15:38',1,'GAM 325',NULL,NULL),(60,'Développement de Jeux Orienté Objets','<p>OBJECT-ORIENTED GAME DEVELOPMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:14:50',1,'GAM 372',NULL,NULL),(61,'Programmation du Moteur de Jeu I','<p>GAME ENGINE PROGRAMMING I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:13:50',1,'GAM 374',NULL,NULL),(62,'Programmation du Moteur de Jeu II','<p>GAME ENGINE PROGRAMMING II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:12:59',1,'GAM 377',NULL,NULL),(63,'Développement des Jeux Multijoueurs','<p>MULTIPLAYER GAME DEVELOPMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:11:56',1,'GAM 390',NULL,NULL),(64,'Projet de Développement des Jeux I','<p>GAME DEVELOPMENT PROJECT I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:11:01',1,'GAM 394',NULL,NULL),(65,'Projet de Développement des Jeux II','<p>GAME DEVELOPMENT PROJECT II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:10:33',1,'GAM 395',NULL,NULL),(66,'Architecture des Ordinateurs & Systèmes d’Exploitation','<p class=\"ql-align-justify\">Ce cours est une introduction à l\'architecture informatique et aux systèmes d\'exploitation en mettant l\'accent sur les systèmes de réseau. Les sujets traités comprennent les composants et fonctions informatiques, les circuits logiques, la gestion des processus, la gestion de la mémoire, la gestion des fichiers, les interruptions et les périphériques E / S, ainsi que les réseaux informatiques, les systèmes distribués et l\'administration réseau. Les étudiants auront plusieurs laboratoires pratiques utilisant un environnement Linux et utiliseront le script Shell pour les systèmes de base et l\'administration des réseaux.&nbsp;</p><p class=\"ql-align-justify\"><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:42:24',1,'TDC 311',NULL,NULL),(67,'Principes de Transmission des Données','<p class=\"ql-align-justify\">Théorie et composants des systèmes de communication de données, des modes, des codes et des techniques de détection d\'erreur de transmission de données, les protocoles de réseau et les procédures de contrôle de ligne, les installations de support de communication et la planification du système.</p><p><br></p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:52:31',1,'TDC 362',NULL,NULL),(69,'Technologies VoIP','<p>Une étude détaillée des systèmes de transmission, de signalisation et de commutation des réseaux vocaux publics et privés basés sur les installations. Numérisation et transmission de la voix sur les infrastructures à commutation de circuits et à commutation par paquets. Techniques d\'intégration de téléphonie informatique. Problèmes de qualité de service dans les systèmes intégrés de voix sur données. Le cours peut comprendre des travaux en laboratoire avec la plate-forme PBX.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 17:38:59',1,'TDC 364',NULL,NULL),(71,'Techniques de Communication en Equipe','<p>Une étude sur les variables fonctionnant dans les interactions de groupe. Le cours combine les principes théorique avec la pratique, en participant à des expériences en petits groupes. Les chapitres abordés comprennent la formation de groupes, les formats de groupe, les approches organisationnelles, les modèles de prise de décisions, l\'observation et l\'évaluation en groupe.&nbsp;(Anciennement CMNS 212).</p>','subject.jpg','2017-01-08 04:06:25','2017-03-27 07:19:54',1,'ORGC 212 ',NULL,NULL),(72,'Technique de communication professionnelle','<p>Technique de communication professionnelle</p>','subject.jpg','2017-01-08 04:06:25','2017-01-09 19:15:41',1,'CMN 104',NULL,NULL),(73,'Technologies des Réseaux d’Accès','<p>Une étude des technologies de ligne d\'accès utilisées pour accéder à Internet et à d\'autres services de réseau d\'entreprise. Parmi les chapitres abordés, figurent le transport DS1, DS3 et SONET traditionnel, ainsi que le réseau numérique à intégration de services (RNIS), la ligne d\'abonné numérique (DSL), les modems par câble, les services par satellite, le mode de transfert asynchrone (ATM) et les méthodes d’accès aux données sans fil.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 21:50:26',1,'TDC 372',NULL,NULL),(74,'Protocoles Réseaux Avancés','<p>Ce cours examine plusieurs sujets avancés relatifs aux protocoles de réseau, en mettant l\'accent en particulier sur les technologies actuelles et avancées de l\'Internet, les protocoles et les problèmes opérationnels. Le système de routage global qui s\'exécute sur le BGP, le système de noms de domaine (DNS) et les problèmes de sécurité inter-réseau, par exemple, recevront tous une attention significative. Puisqu’il s\'agit d\'un cours combiné, l\'un des chapitres sur lesquels nous allons également passer un certain temps est le protocole de contrôle de transmission (TCP), à titre d’exemple d\'un protocole qui vise à fournir un contrôle de flux et une fiabilité de bout en bout. Le développement et les défis continus du système Internet, ses exigences de conception, de développement et de support seront couvertes. Les systèmes opérationnels importants utilisant NTP, SNMP et syslog recevront également une certaine attention. Les services de sécurité et les protocoles tels que SSL / TLS et SSH seront examinés. Comme la demande et le temps le permettent, nous pouvons couvrir un certain nombre de chapitres sur les protocoles de réseau avancé.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:41:30',1,'TDC 375',NULL,NULL),(75,'Projet de Fin d’Etude','<p>Le cours Network Projects rassemble les chapitres abordés tout au long des cours de premier cycle des étudiants dans une série de projets réalistes et réfléchissants ainsi que des discussions en classe.</p><p>Les étudiants recevront des projets d\'études de cas réalistes impliquant des entreprises et des groupes communautaires ayant des besoins de réseau, des besoins d’utilisateurs et des budgets différents. Les étudiants devront analyser comment l\'infrastructure de réseau peut avoir un impact sur les utilisateurs dans leurs activités quotidiennes, la communication et l\'interaction interpersonnelle.</p><p>Les étudiants développeront des solutions de communication détaillées pour répondre à ces besoins et exigences tout en tenant compte de l\'impact social, éthique et économique de ces solutions.</p><p>Les étudiants effectueront également des recherches sur la façon dont l\'accès aux technologies aura des répercussions sur les individus et les populations, et nous discuterons de ces aspects en classe.</p><p>Les étudiants seront responsables de la mise en œuvre complète d\'une infrastructure d\'entreprise réaliste dans le laboratoire de télécommunications.</p><p>Pour l\'étude de cas majeure, les étudiants travailleront dans de petits groupes de consultants en concurrence pour les activités de mise en œuvre du réseau d\'une grande entreprise.</p>','subject.jpg','2017-01-08 04:06:25','2017-03-24 18:42:04',1,'TDC 376',NULL,NULL),(76,'Certified Ethical Hacker (CEH)',NULL,'subject.jpg','2017-01-08 13:53:55','2017-01-08 13:53:55',1,'CEH',NULL,NULL),(77,'Windows Server 2012',NULL,'subject.jpg','2017-01-08 13:54:49','2017-01-08 13:54:49',1,'MCSA',NULL,NULL),(78,'Cisco CCNA Routing & Routing',NULL,'subject.jpg','2017-01-08 13:58:41','2017-01-08 13:58:41',1,'CCNA R&S',NULL,NULL),(79,'Oracle Certified  Associate',NULL,'subject.jpg','2017-01-08 13:59:38','2017-01-09 10:47:33',1,'OCA',NULL,NULL),(80,'Oracle Certified Associate Java Programmer',NULL,'subject.jpg','2017-01-08 14:01:36','2017-01-08 14:01:36',1,'OCAJp',NULL,NULL),(81,'Mongodb Certified Developer Associate',NULL,'subject.jpg','2017-01-08 14:02:37','2017-01-08 14:02:37',1,'MCDA',NULL,NULL),(82,'Certified Master Mobile Application Developer',NULL,'subject.jpg','2017-01-08 14:03:29','2017-01-08 14:03:29',1,'MMAD',NULL,NULL),(83,'RedHat Certified System Administrator',NULL,'subject.jpg','2017-01-08 14:06:35','2017-01-08 14:06:35',1,'RHCSA',NULL,NULL),(84,'Economie et Gestion',NULL,'subject.jpg','2017-01-09 09:05:09','2017-01-10 09:55:29',1,'DEG',NULL,NULL),(87,'VMware Certified Professional',NULL,'subject.jpg','2017-01-09 10:30:20','2017-01-09 10:30:20',1,'VCP',NULL,NULL),(88,'Outils, Méthodologies et Formalismes en Programmation','<p>Dans ce cours, les étudiants étudient une application particulière de l\'informatique. Les élèves apprennent les outils, les méthodologies et les formalismes utilisés dans une zone de calcul particulière et les appliquent à développer des systèmes de travail. Les cours mettent l\'accent sur l\'initiative des étudiants pour étudier le contexte de l\'application, apprendre de nouveaux outils (y compris les langues et les API), étudier des algorithmes et des exemples de code et travailler sur des projets. Les sujets varieront selon l\'intérêt et la perspective du membre du corps professoral.</p>','subject.jpg','2017-01-09 11:29:12','2017-03-24 18:40:36',1,'CSC 299',NULL,NULL),(89,'Les Bases de Données','<p>Une introduction aux systèmes de bases de données modernes. Le cours couvre les concepts et les techniques traditionnels des systèmes de bases de données, y compris le modèle relationnel, le SQL, les index et la normalisation ainsi qu\'une sélection de thèmes avancés tels que les contraintes et déclencheurs, les transactions, la programmation de base de données, les données semi-structurées et le SQL récursif.</p><p><br></p>','subject.jpg','2017-01-09 11:40:50','2017-03-24 20:43:57',1,'CSC 355',NULL,NULL),(90,'Les Systèmes Distribués','<p>Une introduction aux systèmes distribués. Les thèmes peuvent inclure: </p><ul><li>L\'architecture des systèmes distribués; </li><li>La mise en réseau; </li><li>Les protocoles orientés vers des datagrammes et des flux; </li><li>La programmation réseau (par exemple, l\'API sockets);</li><li>L\'appel de procédure distante et invocation de méthode à distance; </li><li>Les processus et fils; </li><li>La migration de code;</li><li>Les noms des entités non mobiles et mobiles; </li><li>La cryptographie et la sécurité.</li></ul>','subject.jpg','2017-01-09 11:43:46','2017-03-24 20:41:21',1,'CSC 376',NULL,NULL),(91,'Développement d’Applications avec la Programmation Orientée Objet','<p>Principes, techniques et outils de modélisation orientée objet, conception, implémentation et test de systèmes logiciels à grande échelle. Les sujets comprennent les modèles de conception, les cadres applicatifs, la conception architecturale et les applications du processus de développement de logiciels afin d\'améliorer l\'extensibilité, la maintenabilité et la fiabilité des systèmes logiciels.</p>','subject.jpg','2017-01-09 11:45:59','2017-03-24 22:14:54',1,'SE 350',NULL,NULL),(92,'Introduction aux Système d\'Exploitaion','<p>Un cours avancé sur la conception et la mise en œuvre des systèmes d\'exploitation. La gestion et l\'ordonnancement des processus, la gestion de la mémoire, les systèmes de fichiers, les pilotes de périphériques, le contrôle d\'accès et la virtualisation seront abordés. L\'accent sera mis sur la mise en œuvre des composants d\'un système d\'exploitation fonctionnel.</p><p><br></p>','subject.jpg','2017-01-09 11:47:26','2017-03-24 20:35:44',1,'CSC 343',NULL,NULL),(93,'Projet de Développement d’Applications','<p>Ce cours vous donnera une expérience «<strong>réelle</strong>» dans le développement d\'un projet de logiciel assez important en d\'équipe. Nous passerons par toutes les phases principales / activités de développement et en plus de livrer une application déployée fonctionnant à temps. Vous fournissez également toute la documentation associée (plan de projet, document d\'exigences, document de conception, plan de test et procédures et plan de déploiement ).</p><p>&nbsp;</p><p>Pour ce faire en 10 semaines, nous devrons utiliser des techniques de développement itératives ou agiles.</p><p>&nbsp;</p><p>Les règles:</p><p> - Tous les élèves seront affectés à une équipe.</p><p> - Chaque personne est responsable du projet ENTIER. La contribution particulière de chaque membre dépend du groupe.</p><p> - Il se peut que vous soyez obligé de faire des recherches et d\'absorber du matériel technique vous-même. Par exemple, cela peut nécessiter l\'apprentissage d\'un nouveau langage de programmation, l\'installation de logiciels sur votre ordinateur personnel sans l\'aide de l\'instructeur ou l\'achat de livres par votre groupe à vos frais pour vous aider dans vos tâches.</p><p>Cette classe est conçue pour les étudiants à étudier, pratique, de nombreux aspects du développement d\'un grand projet collaboratif, logiciel. À cette fin, les étudiants seront placés dans des groupes de projet, et vont construire et présenter un projet logiciel complet sur les dix semaines du trimestre.</p><p>Les étudiants seront évalués sur leur compréhension, l\'utilisation et les techniques appropriées des sujets de cours suivants:</p><p> Concevoir le concept préliminaire et la technologie.</p><p> Gérer la planification du groupe de projet.</p><p> Développer des exigences logicielles formelles.</p><p> Concevez et / ou choisissez Logiciel système.</p><p> Participer à la gestion de l\'équipe de projet, y compris les concepts de dynamique de groupe.</p><p> A organiser la maintenance du site Web administratif pour les groupes de projet.</p><p> Établir des procédures pour la gestion du temps, la projection et la tenue de registres.</p><p> Planifier et exécuter les tests de logiciels nécessaires.</p><p> Planifier et exécuter des études HCI, requises lorsque des majors HCI sont présents.</p><p> Développer toute la documentation du projet.</p><p> Gérer les sauvegardes et le contrôle des versions.</p><p> Compétences en présentation sous pression exigeant une préparation technique solide.</p><p> Planifier et exécuter correctement la &nbsp;Programmation d\'un système logiciel robuste et fonctionnel qui répond aux spécifications.</p>','subject.jpg','2017-01-09 11:49:39','2017-03-24 21:25:41',1,'CSC 394',NULL,NULL),(94,'Probabilités & Statistiques',NULL,'subject.jpg','2017-01-10 08:59:50','2017-01-10 09:01:42',1,'PS',NULL,NULL),(95,'Les Technologies de Data Center & Could Computing',NULL,'subject.jpg','2017-01-10 09:50:09','2017-01-10 09:50:09',1,'CS 001',NULL,NULL),(96,'Virtualisation, Stokage et Protection des données',NULL,'subject.jpg','2017-01-10 10:07:00','2017-01-10 10:07:00',1,'CS 002',NULL,NULL),(97,'Sécurité des Data Center',NULL,'subject.jpg','2017-01-10 10:07:19','2017-01-10 10:07:19',1,'CS 003',NULL,NULL),(98,'Techniques d’expressions écrites et orales I','<p class=\"ql-align-justify\">Une introduction aux formes, attentes et conventions de l\'écriture au niveau collégial. L\'accent est mis sur l\'analyse de l\'auditoire, la position rhétorique et la nature du processus de composition.</p><p><br></p>','subject.jpg','2017-01-23 09:10:32','2017-03-24 17:06:15',1,'WRD 103',NULL,NULL),(99,'Techniques d’expressions écrites et orales II','<p>Développer un argument convaincant avec des informations et des preuves tirées de diverses sources. Mettre l\'accent sur des stratégies de recherche efficaces et l\'utilisation professionnelle des sources.</p>','subject.jpg','2017-01-23 09:10:55','2017-03-24 17:07:19',1,'WRD 104',NULL,NULL),(100,'Anglais Technique I','<p>Ce cours a été conçu pour ceux et celles souhaitant améliorer leur anglais dans le domaine spécifique des TIC. Les cours se focalisent sur le développement des compétences de communication, les styles et les techniques de négociation, la présentation, l’anglais social et l’écrit, mais surtout sur le vocabulaire et les expressions requises dans l’exercice de votre profession et ce dans la spécialité choisie.&nbsp;</p>','subject.jpg','2017-01-23 09:11:37','2017-03-25 15:55:29',1,'MGT 200',NULL,NULL),(101,'Développement Personnel','<p>Ce cours permet aux étudiants d\'acquérir des&nbsp;méthodes et découvrir des outils dont ils ont besoin pour atteindre plus facilement leurs objectifs professionnels et personnels. les objectifs de ce cours sont les suivants:</p><ul><li>Apprendre à mieux vous connaître pour aller plus loin dans votre développement personnel et voir les événements s\'enchaîner les uns aux autres dans le sens de vos objectifs;</li><li>Acquérir des outils et méthodes de développement personnel pour s\'affirmer dans son environnement professionnel et&nbsp;trouver des solutions là où les autres ne voient que des problèmes;</li><li>Disposer des compétences pour aider vos collaborateurs où vos collègues à trouver en eux de nouvelles ressources pour offrir à l\'entreprise le moyen d\'accéder à de nouvelles performances;</li><li>S\'approprier des outils DEFI qui font partie intégrante de cette formation développement personnel et optimiser votre positionnement relationnel par une meilleure compréhension des autres;</li><li>Découvrir les techniques du développement personnel qui vous permettront d\'atteindre plus facilement vos objectifs et améliorer l\'image que vous avez de vous-même;</li><li>Intégrer les méthodes du développement personnel vous permettant de devenir maître de vos émotions pour mieux valoriser votre potentiel personnel et accroître votre impact professionnel;</li><li>Améliorer votre relation avec vous-même, avec les autres et créer les conditions pour vous sentir plus heureux, plus motivé, plus maître de vous et de votre vie;</li><li>Apprendre à ajuster votre mode de fonctionnement pour dégager de l\'assurance et garder en toutes circonstances votre sang-froid que donne la maîtrise de soi.</li></ul>','subject.jpg','2017-01-23 09:12:01','2017-03-25 16:01:01',1,'MGT 201',NULL,NULL),(102,'Economie','<p>L\'objectif de cours d\'économie est la compréhension du fonctionnement de l\'entreprise en tant que système organisationnel, d\'une part, et l\'étude des principes d\'économie générale, relations entre acteurs économiques et interdépendance des économies dans le système international d\'autre part.</p>','subject.jpg','2017-01-23 09:12:20','2017-03-25 16:02:13',1,'MGT 202',NULL,NULL),(104,'Installation & Configuration de Windows 10','<p>Cette formation vous permettra de découvrir les évolutions de Windows 10 et l\'administration du poste de travail. L’intégration des appareils mobiles en toute sécurité dans la gestion globale de l’informatique dans Windows 10 est un des objectifs majeur de cette version. Les nouvelles adaptations de l’interface cherchent à rapprocher les utilisateurs de la version 7 et inférieure tout en gardant, en améliorant les nouveaux concepts très puissants de Windows 8, déroutants au début si la philosophie suivie par Microsoft n\'est pas comprise.</p><p>Au-delà de l\'aspect ergonomique beaucoup de nouveautés techniques vont vous permettre de tirer pleinement profit du nouvel OS de Microsoft. Cette formation Windows 10 constitue un point d\'entrée idéal pour les personnes en charge de l\'administration de Windows 10 ou de la veille technologique. Concrètement, à l\'issue de ce cours, vous serez capable de :</p><ul><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;Installer ou de migrer de Vista, Seven ou 8/8.1 vers Windows 10,</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Déployer Windows 10</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Utiliser les nouvelles fonctionnalités de Windows 10</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maîtriser le paramétrage technique de l\'interface,</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Configurer le réseau</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Gérer la sécurité de Windows 10</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maîtriser les performances du démarrage du système,</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maîtriser les nouvelles possibilités de stockage (Cloud, images ISO ou VHD, ...),</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Optimiser les performances et la disponibilité du système.</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sauvegarder et restaurer Windows 10</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Résoudre des problèmes réseaux, systèmes, matériels,</li><li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Méthodologie de résolution des problèmes</li><li>        Mise en œuvre d’une maintenance proactive</li></ul>','subject.jpg','2017-01-23 09:14:43','2017-03-24 18:47:14',1,'MCSA 70-698',NULL,NULL),(105,'Configuration des Appareils Windows','<p>Cette formation vous permettra de découvrir les évolutions de Windows 10 et l\'administration du poste de travail. L’intégration des appareils mobiles en toute sécurité dans la gestion globale de l’informatique dans Windows 10 est un des objectifs majeur de cette version. Les nouvelles adaptations de l’interface cherchent à rapprocher les utilisateurs de la version 7 et inférieure tout en gardant, en améliorant les nouveaux concepts très puissants de Windows 8, déroutants au début si la philosophie suivie par Microsoft n\'est pas comprise.</p><p>Au-delà de l\'aspect ergonomique beaucoup de nouveautés techniques vont vous permettre de tirer pleinement profit du nouvel OS de Microsoft. Cette formation Windows 10 constitue un point d\'entrée idéal pour les personnes en charge de l\'administration de Windows 10 ou de la veille technologique. Concrètement, à l\'issue de ce cours, vous serez capable de :</p><ul><li>Installer ou de migrer de Vista, Seven ou 8/8.1 vers Windows 10,</li><li>Déployer Windows 10</li><li>Utiliser les nouvelles fonctionnalités de Windows 10</li><li>Maîtriser le paramétrage technique de l\'interface,</li><li>Configurer le réseau</li><li>Gérer la sécurité de Windows 10</li><li>Maîtriser les performances du démarrage du système,</li><li>Maîtriser les nouvelles possibilités de stockage (Cloud, images ISO ou VHD, ...),</li><li>Optimiser les performances et la disponibilité du système.</li><li>Sauvegarder et restaurer Windows 10</li><li>Résoudre des problèmes réseaux, systèmes, matériels,</li><li>Méthodologie de résolution des problèmes </li><li>Mise en œuvre d’une maintenance proactive</li></ul>','subject.jpg','2017-01-23 09:15:17','2017-03-24 17:32:17',1,'MCSA 70-697',NULL,NULL),(106,'Mathématiques III','<p>Théorème de l\'hôpital, Intégrales, Séquences et séries incorrectes, Polynômes de Taylor.</p>','subject.jpg','2017-01-23 09:21:47','2017-03-27 07:32:55',1,'MAT 140c',NULL,NULL),(107,'Anglais Technique II','<p>Ce cours a été conçu pour ceux et celles souhaitant améliorer leur anglais dans le domaine spécifique des TIC. Les cours se focalisent sur le développement des compétences de communication, les styles et les techniques de négociation, la présentation, l’anglais social et l’écrit, mais surtout sur le vocabulaire et les expressions requises dans l’exercice de votre profession et ce dans la spécialité choisie. </p>','subject.jpg','2017-01-23 09:22:21','2017-03-27 07:14:58',1,'MGT 200b',NULL,NULL),(108,'Initiation au Droit des TIC','<p>Dans ce cours seront étudiés le droit contractuel de l\'informatique, le droit extra-</p><p>contractuel informatique et le droit pénal informatique</p>','subject.jpg','2017-01-23 09:22:45','2017-03-25 15:59:41',1,'MGT 203',NULL,NULL),(109,'Installation et configuration de Microsoft Windows Server','<p>La formation Installation et configuration de Microsoft Windows Server 2012 R2 est la première d\'une série de trois modules qui permettent aux participants d\'acquérir les compétences et connaissances nécessaires pour mettre en application une infrastructure Microsoft Windows Server 2012 ou Windows Server 2012 R2 dans un environnement réseau d’entreprise.</p><p>Les tâches et compétences telles que Active Directory, les services réseaux et la configuration Hyper-V seront abordées.</p>','subject.jpg','2017-01-23 09:24:08','2017-03-24 17:46:32',1,'MCSA 70-410',NULL,NULL),(110,'Administrer Microsoft Windows Server','<p>La formation Administrer Microsoft Windows Server 2012 R2 est la deuxième d\'une série de trois cours qui permettent aux participants d’acquérir les compétences et connaissances pour mettre en œuvre une infrastructure Windows Server 2012/Windows Server 2012 R2 dans un environnement existant. Ce module couvre les tâches d\'administration nécessaires pour maintenir une infrastructure Windows Server 2012, telles que la mise en œuvre des images serveurs, la gestion des utilisateurs et des groupes avec AD DS et les stratégies de groupe, l\'accès distant et les stratégies réseaux, la sécurité des données et la gestion de la surveillance et des mises à jour.</p>','subject.jpg','2017-01-23 09:24:33','2017-03-24 17:47:44',1,'MCSA 70-411',NULL,NULL),(111,'Configuration avancée des services Microsoft Windows Server','<ul><li>Comprendre comment implémenter chaque service AD de Windows Server 2012 R2;</li><li>Être capable d\'assurer la mise en production, l\'administration et la sécurisation des services de domaine Active Directory;</li><li>Être capable de gérer le déploiement des services en environnement Windows Server 2012;</li><li>Être en mesure d\'implémenter, maintenir et dépanner des clusters dans un environnement d\'entreprise.</li></ul><p><br></p>','subject.jpg','2017-01-23 09:24:50','2017-03-24 17:49:14',1,'MCSA 70-412',NULL,NULL),(112,'Introduction à la gestion des projets','<p>Acquérir les méthodes et les outils fondamentaux de la gestion de projet pour piloter un projet avec succès et se doter d\'une boîte à outils.</p><p>A l\'issue de la formation, les étudiants seront capables de :</p><p>&nbsp;&nbsp;&nbsp;S\'approprier les notions clés de la gestion de projet ;</p><p>&nbsp;&nbsp;&nbsp;Identifier le rôle et les responsabilités du chef de projet ;</p><p>&nbsp;&nbsp;&nbsp;Identifier les étapes clés d\'un projet et le processus de mise en œuvre ;</p><p>&nbsp;&nbsp;&nbsp;Conduire un projet en mettant en œuvre une méthode et des outils opérationnels ;</p><p>&nbsp;&nbsp;&nbsp;Définir les instances et acteurs d\'un projet ;</p><p>&nbsp;&nbsp;&nbsp;Débloquer les situations difficiles dans la gestion de projet.</p>','subject.jpg','2017-01-23 09:26:25','2017-03-25 15:58:51',1,'MGT 204',NULL,NULL),(113,'Entreprenariat','<p>Ce cours a pour objectif de fournir aux étudiants une méthodologie et une expérience pratique, par le biais de la construction du business plan social d’une nouvelle entreprise dont la mission prédominante est sociale (ou environnementale).</p><p>Plus largement, il permet aux étudiants de comprendre les enjeux spécifiques relatifs à la création et à la gestion d’une entreprise sociale. Ce cours permet en</p><p>outre aux étudiants de développer leurs compétences entrepreneuriales.</p><p>Les étudiants qui envisagent de créer leur propre entreprise sociale auront la possibilité de démarrer leur projet à l’occasion de ce cours, alors que les</p><p>autres acquerront une précieuse pratique en développement d’entreprise.</p><p>A la fin du cours, les étudiants devront :</p><p>- Savoir construire et rédiger le business plan d’une entreprise sociale;</p><p>- Présenter oralement ce business plan social à des partenaires et investisseurs </p><p>potentiels;</p><p>- Evaluer de façon critique le business plan d’une entreprise</p>','subject.jpg','2017-01-23 09:26:43','2017-03-25 15:57:34',1,'MGT 205',NULL,NULL),(114,'Réseaux Mobiles & Réseaux Sans Fil','<p class=\"ql-align-justify\">Un aperçu des technologies sans fil de transmission de la voix et des données. Systèmes analogiques et numériques pour les communications vocales cellulaires. Les opérations de système de réseau sans fil, de gestion et de signalisation. Systèmes satellitaires pour voix, vidéo, données et pagination. Réseau local sans fil et la technologie de transmission des réseaux étendus. Obtenir une compréhension globale de la théorie des systèmes cellulaires, la conception, la gestion et les opérations.</p><p class=\"ql-align-justify\">Les matériels sans fils suivants seront abordés: Technologies RF, technologies d\'antenne, infrastructure de réseau cellulaire, les systèmes cellulaires (1G), (2G) numérique sans fil (GSM, CDMA), technologie 3G, technologie 3.5G (HSPA), technologie 3,75 G, 4G / LTE, les services de communications personnelles (PCS), les systèmes de radio hyperfréquences et les technologies de données mobiles.</p>','subject.jpg','2017-01-23 10:16:27','2017-03-24 18:42:42',1,'TDC 371',NULL,NULL),(115,'Technologies Data Center','<p>Ce cours est conçu pour fournir une introduction complète à la technologie de stockage et aux problèmes de réseaux liés à l\'infrastructure de stockage d\'informations. Il construit une solide compréhension des technologies de stockage sous-jacentes et prépare les étudiants à apprendre des concepts et des technologies avancés. Les principaux chapitres abordés comprennent les architectures, les fonctionnalités et les avantages des systèmes de stockage intelligent; Les technologies de stockage en réseau telles que FC-SAN, NAS et IP-SAN; Des solutions d\'archivage à long terme telles que CAS; ainsi que le domaine de plus en plus critique de la sécurité de l\'information et le domaine émergent des technologies de virtualisation du stockage.</p><p>Ce cours fournit un aperçu complet de la technologie de stockage en réseau et de l\'infrastructure de stockage d\'informations. Les principaux chapitres abordés concernent les architectures de stockage, les fonctionnalités de service et les avantages des systèmes de stockage intelligent. Les technologies de stockage en réseau incluent le réseau de stockage (SAN), le stockage NAS (Network Attached Storage) et le réseau IP-SAN. Les technologies de stockage avancées sur le stockage de contenu adressé (CAS), la sécurité des informations et la virtualisation du stockage seront également abordés.</p>','subject.jpg','2017-01-23 10:16:50','2017-03-24 18:43:06',1,'TDC 378',NULL,NULL),(116,'Administration des Systèmes RedHat Enterprise Linux I','<p>Cette formation officielle Red Hat cible les personnes qui font leurs premiers pas sous Linux. Elle aborde les points essentiels de l\'administration de serveurs fonctionnant sous Red Hat Enterprise Linux et se concentre sur les vrais problématiques rencontrées en entreprise. Ponctué d\'exercices pratiques, le cours permet aux participants d\'aborder des sujets aussi divers que l\'installation du système, la gestion des disques, mais également la configuration réseau et la sécurité. En s\'appuyant sur les connaissances techniques dont disposent déjà les stagiaires:</p><ul><li>Probablement sur d\'autres systèmes d\'exploitation;</li><li>La formation présente les outils graphiques et en ligne de commande disponibles.</li></ul>','subject.jpg','2017-01-23 10:17:23','2017-03-24 18:43:40',1,'RH-124',NULL,NULL),(117,'Administration des Systèmes RedHat Enterprise Linux II','<p>Ce cours Administration Linux Red Hat s\'adresse principalement aux administrateurs système qui ont la charge à temps plein de systèmes Red Hat Enterprise Linux ciblé en ligne de commande depuis le Shell. A l\'issue de ce cours, les participants seront capables de:</p><ul><li>Administrer les systèmes de fichiers et les volumes logiques LVM;</li><li>Contrôler les accès au système;</li><li>Gérer les packages logiciels RPM;</li><li>Résoudre les problèmes rencontrés.</li></ul>','subject.jpg','2017-01-23 10:17:44','2017-03-24 18:44:48',1,'RH-134',NULL,NULL),(118,'CompTIA A+ 220-901','<p>Le candidat au sortie de cet examen aura acquis les connaissances nécessaires pour:</p><ul><li>Assembler les composants d’un matériel informatique en se basant sur les besoins exprimé par le client</li><li>Installer, configurer et maintenir les périphériques, PCs et logiciels pour les utilisateurs</li><li>Comprendre les bases du réseau et de la sécurité informatique</li><li>Diagnostiquer, résoudre et documenter proprement les pannes communes liées aux matériels et logiciels informatique</li><li>Appliquer proprement les techniques et méthodes de dépannage en environnement IT</li><li>Assurer proprement les services de support en informatique</li><li>Comprendre les bases de la virtualisation, la sauvegarde et du déploiement</li></ul>','subject.jpg','2017-01-23 10:18:03','2017-03-24 18:46:59',1,'220-901',NULL,NULL),(119,'CompTIA A+ 220-902','<p>Le candidat au sortie de cette formation aura acquis les connaissances nécessaires pour:</p><p><br></p><ul><li>Assembler les composants d’un matériel informatique en se basant sur les besoins exprimé par le client</li><li>Installer, configurer et maintenir les périphériques, PCs et logiciels pour les utilisateurs</li><li>Comprendre les bases du réseau et de la sécurité informatique</li><li>Diagnostiquer, résoudre et documenter proprement les pannes communes liées aux matériels et logiciels informatique</li><li>Appliquer proprement les techniques et méthodes de dépannage en environnement IT</li><li>Assurer proprement les services de support en informatique</li><li>Comprendre les bases de la virtualisation, la sauvegarde et du déploiement</li></ul>','subject.jpg','2017-01-23 10:18:21','2017-03-24 18:48:31',1,'220-902',NULL,NULL),(120,'ITIL v3 Foundation','<p><span style=\"background-color: white; color: rgb(51, 51, 51);\">Découvrez comment mettre en œuvre et améliorer vos processus informatiques, les avantages et les défis à relever grâce à la formation ITIL 2011 Foundation. Vous maîtriserez ainsi les cinq grands livres d’ITIL version 2011 et pourrez ensuite organiser votre département informatique de manière plus efficace et efficiente. Vous apprendrez notamment comment mettre en œuvre les processus ITIL, en vous appuyant sur l’expérience de nos formateurs. Cette formation présente une nouvelle approche de la gestion des services informatiques, des processus et des fonctions innovants, et une évolution des processus existants.</span></p><p><span style=\"color: rgb(51, 51, 51);\">A l\'issue de la formation ITIL 2011, les stagiaires seront capables de :</span></p><ul><li><span style=\"color: rgb(51, 51, 51); background-color: white;\">Décrire le cycle de vie de la gestion des services à travers les processus clés d\'ITIL</span></li><li><span style=\"background-color: white; color: rgb(51, 51, 51);\">Décrire les avantages de la mise en œuvre des processus ITIL</span></li><li><span style=\"background-color: white; color: rgb(51, 51, 51);\">Décrire relations et interactions entre les processus ITIL</span></li></ul><p><span style=\"color: rgb(51, 51, 51);\"><span class=\"ql-cursor\">?</span>Décrire les facteurs clés de succès pour une mise en œuvre performante des processus ITIL</span></p>','subject.jpg','2017-01-23 10:19:11','2017-03-24 18:50:47',1,'ITIL v3',NULL,NULL),(121,'Projet & Certification MCSA Windows Server',NULL,'subject.jpg','2017-01-23 10:19:47','2017-01-23 10:19:47',1,'PRJ 300',NULL,NULL),(122,'Projet & Certification CCNA',NULL,'subject.jpg','2017-01-23 10:20:08','2017-01-23 10:20:08',1,'PRJ 301',NULL,NULL),(123,'Projet & Certification RHCSA',NULL,'subject.jpg','2017-01-23 10:20:26','2017-01-23 10:20:26',1,'PRJ 302',NULL,NULL),(124,'Calculus I','<p>Limites, continuité, dérivée, règles de différenciation, dérivées des fonctions trigonométriques et logarithmiques et leurs inverses, applications de la dérivée, extrêmes, esquisses de courbes et optimisation. </p>','subject.jpg','2017-01-23 12:03:33','2017-03-27 07:39:39',1,'MAT 150a',NULL,NULL),(125,'Calculus II','<p>Les intégrales définies et indéfinies, le Théorème Fondamental du Calcul, les applications de l\'intégrale, les techniques d\'intégration. </p>','subject.jpg','2017-01-23 12:05:08','2017-03-27 07:40:57',1,'MAT 150b',NULL,NULL),(127,'Introduction au Génie Logiciel','<p>Ce cours présente aux étudiants les activités réalisées à chaque étape du processus de développement afin qu\'ils puissent comprendre le contexte du cycle de vie complet de tâches spécifiques telles que le codage et les tests. La conception et l\'analyse architecturale, les métriques de niveau de produit et de processus, la gestion de la configuration, les activités d\'assurance de la qualité, y compris les tests d\'acceptation des utilisateurs et les tests unitaires, les compétences en gestion de projet telles que l\'analyse des risques, l\'estimation de l\'effort , La planification de la sortie de projet et l\'éthique de l\'ingénierie logicielle.</p>','subject.jpg','2017-01-23 15:14:32','2017-03-24 22:12:39',1,'SE 325',NULL,NULL),(128,'Développent d’Applications Mobiles sur l’iOS','<p>Ce cours présente les principaux problèmes liés au développement d\'applications pour les appareils mobiles utilisant la plate-forme iOS. Les étudiants apprendront le langage Swift, l\'IDE XCode, UIKit et d\'autres cadres, les éléments et l\'architecture des interfaces utilisateur, et plus encore. Les étudiants seront exposés à l\'architecture du système iOS, y compris la gestion de la mémoire, MVC, les délégués et les threads. Les sujets comprendront également la compréhension et la gestion des événements multi-touch, des gestes et des événements de mouvement.</p>','subject.jpg','2017-01-23 15:18:42','2017-03-24 22:10:51',1,'CSC 371',NULL,NULL),(129,'L’Ethique en Technologie','<p>La technologie de l\'information et le rythme rapide où elle a progressé ont eu un impact énorme sur nos vies. Les changements ont été rapides et la capacité humaine de les traiter est limitée. On a dit que notre technologie a dépassé notre humanité. Ce cours étudiera les nouvelles responsabilités que la technologie présente et notre capacité à faire face à ces changements de manière éthique. Les étudiants utiliseront des cadres éthiques qui intègrent l\'informatique et l\'éthique pour développer les compétences requises pour examiner différents ensembles d\'hypothèses et les questionner. Les études de cas fourniront une perspective historique pour l\'analyse.</p>','subject.jpg','2017-01-23 15:19:24','2017-03-24 22:09:26',1,'CSC 208',NULL,NULL),(130,'Architecture & Développement de l’Interface Utilisateur','<p>Principes de conception et de mise en œuvre des interfaces graphiques (GUI). Les étudiants conçoivent une application basée sur l\'interface utilisateur graphique suivant le processus de conception centré sur l\'utilisateur et l\'implémentent à l\'aide de l\'architecture Model-View-Controller. Les sujets abordés comprennent l\'ingénierie d\'utilisation, l\'envoi d\'événements, la programmation multi-thread, les boîtes à outils de widgets GUI, les cadres et la personnalisation.</p>','subject.jpg','2017-01-23 15:28:04','2017-03-24 21:26:43',1,'CSC 360',NULL,NULL),(131,'Frameworks pour le Développement d’Application Web','<p>Ce cours présente des concepts, des techniques, des technologies et des API pour le développement d\'applications Web. L\'objectif principal du cours est le modèle de conception Model-View-Controller utilisé par les frameworks web modernes. Les concepts et techniques couverts incluent la programmation client / serveur, les API d\'abstraction de base de données et JavaScript asynchrone. Exemples de cadres MVC plein-pile comprennent Ruby-on-Rails (écrit en Ruby), Django et TurboGears (écrit en Python).</p>','subject.jpg','2017-01-23 15:28:31','2017-03-24 21:28:33',1,'CSC 308',NULL,NULL),(132,'Tests de Logiciels','<p>Ce cours est conçu pour permettre au spécialiste en génie logiciel de mieux comprendre les ingrédients clés de la création et / ou de la gestion d\'un programme de test réussi pour répondre aux besoins du projet. Les sujets abordés comprennent la planification du cycle de vie des tests, la conception des tests et l\'analyse de la couverture, la complexité, les niveaux de test tels que l\'unité, l\'intégration, le système, les performances et les tests de résistance. On examinera également les meilleures pratiques en matière de tests de logiciels tels que la vérification et la validation, les tests de cycle de vie précoce, les tests basés sur les risques et l\'automatisation, y compris l\'exposition aux méthodes et aux outils d\'automatisation des tests.</p>','subject.jpg','2017-01-23 15:29:16','2017-03-24 22:03:04',1,'SE 333',NULL,NULL),(133,'Agile Software Development','<p>Ce cours se concentre sur les fondamentaux, les principes, les outils et les techniques de développement de logiciels agiles. Les étudiants acquerront des expériences pratiques de développement logiciel agile grâce à des projets traitant de divers aspects du développement agile, y compris la planification, la construction, les tests et l\'intégration. Les étudiants seront en mesure de participer efficacement et de gérer le développement de logiciels agiles en raison de leur réussite de ce cours</p>','subject.jpg','2017-01-23 15:30:02','2017-03-24 22:00:35',1,'SE 359',NULL,NULL),(134,'Développement d’Applications de Classe Entreprise avec la Programmation Orientée Objet','<p>Ce cours se concentre sur l\'application de techniques orientées objet dans la conception et le développement de systèmes logiciels pour les applications d\'entreprise. Parmi les sujets abordés, mentionnons l\'architecture des composants, tels que Java Beans et Enterprise Java Beans, les composants GUI tels que Swing, la connectivité de base de données et les référentiels d\'objets, l\'intégration d\'applications serveur à l\'aide de technologies telles que les servlets, les pages serveur Java, JDBC et RMI, la sécurité et l\'internationalisation.</p>','subject.jpg','2017-01-23 15:30:34','2017-03-24 21:59:15',1,'SE 352',NULL,NULL),(135,'Techniques Avancées de Développement d’Application Internet','<p>Il s\'agit d\'un cours de programmation axé sur les technologies Internet avancées telles que la conception hiérarchisée d\'applications Internet, les transactions, la création de composants et les services Web.</p>','subject.jpg','2017-01-23 15:31:47','2017-03-24 21:56:18',1,'ECT 330',NULL,NULL),(136,'Introduction à XML','<p>Une introduction aux XML (Extensible Markup Language) et aux transformations XML. Syntaxe XML, traitement et validation. Espaces de noms. Transformations utilisant XSLT et XPath. Les applications XML telles que XHTML, RDF, SVG, XSL.</p>','subject.jpg','2017-01-23 15:32:08','2017-03-24 21:55:22',1,'ECT 360',NULL,NULL),(137,'Anglais Technique III','<p>Ce cours a été conçu pour ceux et celles souhaitant améliorer leur anglais dans le domaine spécifique des TIC. Les cours se focalisent sur le développement des compétences de communication, les styles et les techniques de négociation, la présentation, l’anglais social et l’écrit, mais surtout sur le vocabulaire et les expressions requises dans l’exercice de votre profession et ce dans la spécialité choisie. </p>','subject.jpg','2017-01-23 15:32:58','2017-03-27 07:15:17',1,'MGT 200c',NULL,NULL),(138,'Technologies des Sites Web Interactifs','<p class=\"ql-align-justify\"><span style=\"color: rgb(68, 68, 68);\">Principes de conception interactive pour les pages Web et les sites. Modèles de conception pour la navigation d\'information. Utilisation de HTML et de CSS pour produire des pages Web conformes aux normes et à l\'accessibilité. Vue d\'ensemble des technologies prenant en charge le contenu dynamique et interactif.</span></p><p><br></p>','subject.jpg','2017-01-24 07:33:03','2017-03-29 08:58:12',1,'ISM 270',NULL,NULL),(139,'Technologies de Web Scripting Interactif','<p>Script avancé avec JavaScript et le Document-Object Model (DOM) pour la création de pages Web. Principes orientés objet appliqués aux interfaces utilisateur et à la gestion des événements. Application d\'Ajax. Utilisation de bibliothèques telles que jQuery.</p>','subject.jpg','2017-01-24 07:35:00','2017-03-24 17:37:50',1,'IT 238',NULL,NULL),(140,'Design Graphique','<p>Les élèves étudient les principes de composition et de théorie des couleurs, et comment ils sont affectés par le mouvement, la durée et l\'affichage. Les outils de manipulation de vecteur et de bitmap sont explorés</p>','subject.jpg','2017-01-24 07:39:01','2017-03-24 18:56:32',1,'GD 105',NULL,NULL),(142,'Les Frameworks du Développement Web','<p>Étude des cadres de développement Web avancés mettant l\'accent sur les architectures MV * et les frameworks front-end qui prennent en charge les interfaces web réactives. Les étudiants développent des applications Web en utilisant une variété de bibliothèques de code telles que Backbone côté client et node.js côté serveur. Les étudiants font également des recherches sur des cadres additionnels et rapportent leurs avantages relatifs.</p>','subject.jpg','2017-01-24 07:40:50','2017-03-24 19:07:46',1,'IT 338',NULL,NULL),(143,'Développement des Applications sur les Mobiles','<p>Cette classe introduira les étudiants dans le monde de la conception d\'applications mobiles en utilisant un langage de programmation multiplate-forme open source. Les frameworks d\'application Web basés sur HTML5, l\'API, l\'interface utilisateur fonctionnelle, CSS3, les services en nuage.</p>','subject.jpg','2017-01-24 07:41:13','2017-03-24 19:11:50',1,'IT 251',NULL,NULL),(144,'Audit de Vulnérabilités et Tests de Pénétration','<p>Évaluation de la vulnérabilité et tests de sécurité éthique; Examen des préoccupations éthiques et des questions juridiques liées aux activités de vérification de la sécurité; L\'étude et l\'analyse des mécanismes de défense utilisés pour atténuer ces menaces. Il y aura de nombreux exercices pratiques en laboratoire.</p>','subject.jpg','2017-01-24 09:05:39','2017-03-24 20:41:28',1,'CNS 388',NULL,NULL),(145,'Sécurité Physique en Sécurité Informatique','<p>Ce cours présente aux étudiants les processus fondamentaux associés à la discipline de sécurité physique. Ce cours présentera la convergence de la sécurité informatique et la sécurité physique des entreprises, en mettant l\'accent sur la convergence au niveau de la technologie, du processus et de la fonction. Les étudiants étudieront des exemples concrets de mise en œuvre et analyseront l\'efficacité perçue et les économies réalisées. Ce cours est conçu pour les étudiants qui souhaitent comprendre la sécurité physique et informatique dans le cadre de la gestion des risques de l\'entreprise.</p><p><br></p>','subject.jpg','2017-01-24 09:08:12','2017-03-25 16:56:34',1,'CNS 355',NULL,NULL),(146,'Cyber Défense','<p>Une introduction à la résolution de problèmes, des algorithmes et une programmation structurée utilisant un langage de programmation de niveau supérieur. Le cours se concentrera sur les compétences nécessaires au développement d\'algorithmes et aux programmes d\'écriture et de débogage. Les étudiants apprendront comment et quand utiliser les boucles, les conditionnels et les abstractions fonctionnelles dans le contexte de problèmes motivés par des applications réelles.</p><p><br></p>','subject.jpg','2017-01-24 09:08:57','2017-03-25 16:28:44',1,'CNS 389',NULL,NULL),(147,'Projet & Certification CEH (Certified Ethical Hacker)',NULL,'subject.jpg','2017-01-24 11:37:14','2017-01-24 11:37:14',1,'PRJ 303',NULL,NULL),(148,'Projet & Certification CCNA Security',NULL,'subject.jpg','2017-01-24 11:37:51','2017-01-24 11:37:51',1,'PRJ 304',NULL,NULL),(149,'Principes fondamentaux de l\'assurance de l\'information','<p>Ce cours porte sur les éléments fondamentaux de la sécurité informatique et de l\'assurance de l\'information. Les chapitres peuvent inclure la confidentialité, l\'intégrité et la disponibilité; Les politiques de sécurité; authentification; contrôle d\'accès; gestion des risques; évaluation de la menace et de la vulnérabilité; méthodes communes d\'attaque et de défense; questions éthiques. (Anciennement CSC 390).</p>','subject.jpg','2017-03-24 18:00:01','2017-03-25 16:10:31',1,'F 340',NULL,NULL);
/*!40000 ALTER TABLE `SUBJECT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TEACHER`
--

DROP TABLE IF EXISTS `TEACHER`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TEACHER` (
  `TEACHER_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `MATRICULE` varchar(10) NOT NULL,
  `USER_ID` bigint(20) DEFAULT NULL,
  `STATUS` tinyint(4) DEFAULT NULL COMMENT '0=INATIVE, 1 = ACTIVE',
  `CURRENT_SALARY` decimal(10,0) DEFAULT NULL,
  `HIRED_DATE` date DEFAULT NULL,
  `RESUME` text,
  `ALLERGY` text,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `POSITION_ID` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`TEACHER_ID`),
  UNIQUE KEY `UNIQUE_TEACHER` (`MATRICULE`),
  KEY `USER_ID` (`USER_ID`),
  CONSTRAINT `FK_TEACHER_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TEACHER`
--

LOCK TABLES `TEACHER` WRITE;
/*!40000 ALTER TABLE `TEACHER` DISABLE KEYS */;
INSERT INTO `TEACHER` VALUES (1,'123456789',2,1,NULL,'2017-01-04','<p class=\"ql-align-justify\"><span style=\"background-color: white;\">26 ans d’expérience professionnelle,</span></p><p class=\"ql-align-justify\"><span style=\"background-color: white;\">Architecte Sécurité informatique et Data Center, CCNP, CCSP,</span></p><p class=\"ql-align-justify\"><span style=\"background-color: white;\">Diplômé de DePaul University School of Computing, Chicago USA, Nov. 2001,</span></p><p class=\"ql-align-justify\"><span style=\"background-color: white;\">Enseignant/Assistant de TD, Devry University et DePaul Univ., Chicago, USA, </span></p><p class=\"ql-align-justify\"><span style=\"background-color: white;\">Ingénieur en Systèmes de Télécommunications, ENSPT, Abidjan RCI, Mars 1991</span></p>',NULL,'2017-01-04 09:48:12','2017-01-10 01:03:35',1,3),(2,'1234567',5,1,NULL,'2017-01-08','<p class=\"ql-align-justify\">Ingénieur Réseaux &amp; Systèmes</p><p class=\"ql-align-justify\">9 ans d’expérience professionnelle</p><p>CCNP: Cisco Certified Network Professional, Routing &amp; Switching</p><p>MCSE Messaging: Microsoft Certified Solution Expert, Messaging</p><p>MCT (Microsoft Certified Trainer)</p>',NULL,'2017-01-08 10:07:10','2017-01-10 00:21:12',1,4),(3,'21241441',6,1,NULL,'2017-01-09','<p><span style=\"background-color: white; color: rgb(51, 51, 51);\">13 ans d’expérience professionnelle, Software Architect, Manhattan Associates, Atlanta, USA</span></p><p><span style=\"background-color: white; color: rgb(51, 51, 51);\">M.Sc.&nbsp;Genie logiciel, Universite de Sherbrooke, Canada</span></p><p><span style=\"background-color: white; color: rgb(51, 51, 51);\">Ingenieur Genie Electrique, ENSI, Universite de Lome</span></p><p><span style=\"background-color: white; color: rgb(51, 51, 51);\">Oracle SQL (1Z0-007), Sun Certified Java Programmer (SCJP), Java EE (Spring, EJB, RichFaces, RMI, CORBA, JSF, Hibernate, JPA, Angular)</span></p><p><span style=\"background-color: white; color: rgb(51, 51, 51);\">IBM WebSphere, JBOSS, Tomcat, Oracle, DB2, SQL Server, MySQL,IBM AIX, Redhat Linux, Windows Server</span></p>',NULL,'2017-01-09 07:15:32','2017-01-10 00:50:35',1,12),(4,'232421434',7,1,NULL,'2017-01-09','<p><span style=\"background-color: white;\">Trois ans d’expérience professionnelle</span></p><p><span style=\"background-color: white;\">Master 1 en Système Réseau et Sécurité, ESGIS</span></p><p><span style=\"background-color: white;\">CCNP: Cisco Certified Network Professional, Routing &amp; Swithcing</span></p><p><span style=\"background-color: white;\">CCNP Security, </span><span style=\"background-color: rgb(255, 255, 255); color: rgb(68, 68, 68);\">CCNP Data Center</span></p><p><span style=\"background-color: white;\">CCDP : Cisco Certified Design Professional</span></p>',NULL,'2017-01-09 07:31:06','2017-01-10 01:25:58',1,7),(5,'24355454',8,1,NULL,'2017-01-09','<p><span style=\"background-color: white;\">Trois ans d’expérience professionnelle</span></p><p><span style=\"background-color: white;\">Ingénieur Réseaux, option Sécurité des Réseaux, École Supérieure des Communications de Tunis (SUP’COM), Tunis, Tunisie.</span></p><p><span style=\"background-color: white;\">VMware Certified Professional 6 – Data Center Virtualization (VCP6-DCV)</span></p><p><span style=\"background-color: white;\">Certifié Linux Professional Institute LPIC-1</span></p><p><span style=\"background-color: white;\">Certifie ITIL v3 (ITIL 2011)</span></p>',NULL,'2017-01-09 07:32:08','2017-01-10 01:20:22',1,8),(6,'354546456',9,1,NULL,'2017-01-09','<p><span style=\"background-color: white;\">Trois ans d’expérience professionnelle</span></p><p><span style=\"background-color: white;\">Licence en Mathématiques appliquées à l’informatique</span></p><p><span style=\"background-color: white;\">CCNP Routing &amp; Switching</span></p><p><span style=\"background-color: white;\">CCNA&nbsp;Security</span></p><p><br></p>',NULL,'2017-01-09 07:33:06','2017-01-10 01:21:42',1,9);
/*!40000 ALTER TABLE `TEACHER` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TENROLLMENT`
--

DROP TABLE IF EXISTS `TENROLLMENT`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TENROLLMENT` (
  `TENROLLMENT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TEACHER_ID` bigint(20) NOT NULL,
  `EFFECTIVE_DATE` date DEFAULT NULL,
  `COMMENTS` varchar(100) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`TENROLLMENT_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  CONSTRAINT `FK_TENROLLMENT_1` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TENROLLMENT`
--

LOCK TABLES `TENROLLMENT` WRITE;
/*!40000 ALTER TABLE `TENROLLMENT` DISABLE KEYS */;
/*!40000 ALTER TABLE `TENROLLMENT` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TERM`
--

DROP TABLE IF EXISTS `TERM`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TERM` (
  `TERM_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `SHOW_FINAL_RANK` char(1) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TERM_GROUP_ID` mediumint(9) DEFAULT NULL,
  PRIMARY KEY (`TERM_ID`),
  KEY `TERM_GROUP_ID` (`TERM_GROUP_ID`),
  CONSTRAINT `FK_TERM_1` FOREIGN KEY (`TERM_GROUP_ID`) REFERENCES `TERM_GROUP` (`TERM_GROUP_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TERM`
--

LOCK TABLES `TERM` WRITE;
/*!40000 ALTER TABLE `TERM` DISABLE KEYS */;
/*!40000 ALTER TABLE `TERM` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TERM_GROUP`
--

DROP TABLE IF EXISTS `TERM_GROUP`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TERM_GROUP` (
  `TERM_GROUP_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`TERM_GROUP_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TERM_GROUP`
--

LOCK TABLES `TERM_GROUP` WRITE;
/*!40000 ALTER TABLE `TERM_GROUP` DISABLE KEYS */;
/*!40000 ALTER TABLE `TERM_GROUP` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TERM_GROUP_SUMMARY`
--

DROP TABLE IF EXISTS `TERM_GROUP_SUMMARY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TERM_GROUP_SUMMARY` (
  `SUMMARY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_ID` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `TERM_GROUP_ID` mediumint(9) NOT NULL,
  `CLASS_NAME` varchar(50) NOT NULL,
  `GRADE_NAME` varchar(50) DEFAULT NULL,
  `RANK_NBR` int(11) NOT NULL,
  `MARK` double NOT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `NBR_STUDENT` int(11) NOT NULL,
  `MOD_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `DECISION` varchar(50) DEFAULT NULL,
  `COMMENT` text,
  PRIMARY KEY (`SUMMARY_ID`),
  UNIQUE KEY `UQ_TERM_GRP_SUMMARY_1` (`SCHOOLYEAR_ID`,`CLASS_NAME`,`STUDENT_ID`,`TERM_GROUP_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TERM_GROUP_SUMMARY`
--

LOCK TABLES `TERM_GROUP_SUMMARY` WRITE;
/*!40000 ALTER TABLE `TERM_GROUP_SUMMARY` DISABLE KEYS */;
/*!40000 ALTER TABLE `TERM_GROUP_SUMMARY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TERM_SUMMARY`
--

DROP TABLE IF EXISTS `TERM_SUMMARY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TERM_SUMMARY` (
  `SUMMARY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_ID` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `TERM_ID` mediumint(9) NOT NULL,
  `CLASS_NAME` varchar(50) NOT NULL,
  `GRADE_NAME` varchar(50) DEFAULT NULL,
  `RANK_NBR` int(11) NOT NULL,
  `MARK` double NOT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `NBR_STUDENT` int(11) NOT NULL,
  `MOD_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `DECISION` varchar(50) DEFAULT NULL,
  `COMMENT` text,
  PRIMARY KEY (`SUMMARY_ID`),
  UNIQUE KEY `UQ_TERM_SUMMARY_1` (`SCHOOLYEAR_ID`,`CLASS_NAME`,`STUDENT_ID`,`TERM_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TERM_SUMMARY`
--

LOCK TABLES `TERM_SUMMARY` WRITE;
/*!40000 ALTER TABLE `TERM_SUMMARY` DISABLE KEYS */;
/*!40000 ALTER TABLE `TERM_SUMMARY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TEST`
--

DROP TABLE IF EXISTS `TEST`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TEST` (
  `TEST_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `TITLE` varchar(100) DEFAULT NULL,
  `DESCRIPTION` text NOT NULL,
  `BEGIN_MESSAGE` text,
  `END_MESSAGE` text,
  `DURATION` mediumint(9) NOT NULL COMMENT 'DURATION IN MINUTE. 9999 = INFINITE',
  `PRORATE_SCORE` tinyint(4) NOT NULL COMMENT '0 -- USE SCORE FROM QUESTIONS, 1= EQUALY PRORATE SCRORE',
  `SCORE` mediumint(9) NOT NULL DEFAULT '100',
  `CERTIFICATE_SCORE` mediumint(9) NOT NULL DEFAULT '75',
  `DUE_DATE` date DEFAULT NULL,
  `SYSTEM_GENERATED` tinyint(4) NOT NULL DEFAULT '0' COMMENT '0= Random System generated, 1= User directed',
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `PASSWORD` varchar(15) DEFAULT NULL COMMENT 'PROTECT THE QUIZ',
  `IS_PUBLIC` tinyint(4) NOT NULL DEFAULT '0',
  `SHOW_EACH_ANSWER` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'SHOW ANSWER AFTER EACH QUESTION',
  `SHOW_ALL_ANSWERS` tinyint(4) NOT NULL DEFAULT '0' COMMENT 'SHOW ANSWERS AT THE END',
  `SHOW_RATING` tinyint(4) NOT NULL DEFAULT '0' COMMENT '0 - Do not display question rating, 1 - Display questions rating',
  `SHOW_LIVE_SCORE` tinyint(4) NOT NULL,
  `SHOW_POINTS` tinyint(4) NOT NULL DEFAULT '0',
  `ALLOW_MULTIPLE_TRIAL` tinyint(4) NOT NULL COMMENT '0- Not allow users to pass multiple times, 2 - allow',
  `CAN_CONTINUE_LATER` tinyint(4) NOT NULL COMMENT '0- Test in one shot, 1- Can continue later',
  `RESULT_DAYS` mediumint(9) NOT NULL DEFAULT '999999' COMMENT 'NUMBER OF DAYS TO KEEP RESULTS -- 999999 = INFINITE',
  `CAN_PRINT` tinyint(3) unsigned zerofill DEFAULT '001' COMMENT '1= YES, 0 = No',
  `SUBJECT_ID` bigint(20) NOT NULL,
  `QUESTION_PER_PAGE` mediumint(9) NOT NULL DEFAULT '1',
  `LEVEL_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`TEST_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TEST`
--

LOCK TABLES `TEST` WRITE;
/*!40000 ALTER TABLE `TEST` DISABLE KEYS */;
/*!40000 ALTER TABLE `TEST` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TESTIMONY`
--

DROP TABLE IF EXISTS `TESTIMONY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TESTIMONY` (
  `TESTIMONY_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `COMMENTS` text NOT NULL,
  `TESTIMONY_DATE` date NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `USER_ID` bigint(20) NOT NULL,
  `TEACHER_ID` bigint(20) DEFAULT NULL,
  `STATUS` tinyint(4) DEFAULT '1',
  `RANK` bigint(20) DEFAULT NULL,
  `APPROVED_BY` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`TESTIMONY_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  KEY `APPROVED_BY` (`APPROVED_BY`),
  CONSTRAINT `FK_TEACHER_2` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`),
  CONSTRAINT `FK_TEACHER_3` FOREIGN KEY (`APPROVED_BY`) REFERENCES `USERS` (`USER_ID`),
  CONSTRAINT `FK_TESTIMONY_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TESTIMONY`
--

LOCK TABLES `TESTIMONY` WRITE;
/*!40000 ALTER TABLE `TESTIMONY` DISABLE KEYS */;
INSERT INTO `TESTIMONY` VALUES (1,'<p>En tant que juriste publiciste de formation, je me suis inscrit en formation d\'Administration Réseaux et Systèmes sur 15 mois à IPNET Experts SA. Je suis actuellement certifié CCNA après 8 mois de formation et j\'avoue que mon passage à IPNET m\'a permis de m\'imprégner dans l\'univers des réseaux informatiques. Je suis satisfait de la formation proposée et des modules enseignés.</p>','2017-01-15','2017-01-15 08:43:16','2017-01-15 08:59:21',1,10,NULL,1,1,1),(2,'<p>IPNET nous offre des cours et une pratique intense que n’aurait pas connus dans les autres universités de la place. Grace à cette formation à cette formation à IPNET, j’ai puis avoir mon CCNA. Je suis très satisfait de la formation reçue : le local, les laboratoires dédié spécialement pour la pratique des étudiants et tous les formateurs qui sont vraiment de taille.</p>','2017-01-15','2017-01-15 08:51:55','2017-01-15 08:59:29',1,11,NULL,1,2,1),(3,'<p>La formation « devenir administrateur réseaux et systèmes » d’une durée de quinze mois m’a permis d’acquérir beaucoup de notions de base sur le réseau, les systèmes et sa sécurité ansi qu\'une bonne maitrise du<span style=\"color: rgb(68, 68, 68);\"> calcul binaire, découpage des sous-réseaux, Windows 8/server 2012, </span></p><p>La formation s’est bien déroulée et corronner le tout, j’ai obtenu deux certifications à savoir le CCNA et ITIL 2011.</p>','2017-01-15','2017-01-15 08:57:53','2017-01-15 09:04:20',1,12,NULL,1,3,1);
/*!40000 ALTER TABLE `TESTIMONY` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TEST_QUESTION`
--

DROP TABLE IF EXISTS `TEST_QUESTION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TEST_QUESTION` (
  `TQ_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `QUESTION_SEQ` mediumint(9) NOT NULL,
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `TEST_ID` bigint(20) NOT NULL,
  `SCORE` mediumint(9) DEFAULT '0',
  `QUESTION_ID` bigint(20) NOT NULL,
  PRIMARY KEY (`TQ_ID`),
  KEY `QUESTION_ID` (`QUESTION_ID`),
  KEY `TEST_ID` (`TEST_ID`),
  CONSTRAINT `FK_TEST_QUESTION_1` FOREIGN KEY (`QUESTION_ID`) REFERENCES `QUESTION` (`QUESTION_ID`),
  CONSTRAINT `FK_TEST_QUESTION_2` FOREIGN KEY (`TEST_ID`) REFERENCES `TEST` (`TEST_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TEST_QUESTION`
--

LOCK TABLES `TEST_QUESTION` WRITE;
/*!40000 ALTER TABLE `TEST_QUESTION` DISABLE KEYS */;
/*!40000 ALTER TABLE `TEST_QUESTION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TIMETABLE`
--

DROP TABLE IF EXISTS `TIMETABLE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TIMETABLE` (
  `TIMETABLE_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `DAYOFWEEK` varchar(10) NOT NULL,
  `BEGIN_TIME` varchar(5) NOT NULL,
  `END_TIME` varchar(5) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `TERM_ID` mediumint(9) DEFAULT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `CLASS_ID` mediumint(9) NOT NULL,
  `COURSE_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`TIMETABLE_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  KEY `CLASS_ID` (`CLASS_ID`),
  KEY `COURSE_ID` (`COURSE_ID`),
  CONSTRAINT `FK_TIMETABLE_2` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_TIMETABLE_3` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_TIMETABLE_4` FOREIGN KEY (`COURSE_ID`) REFERENCES `COURSE` (`COURSE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TIMETABLE`
--

LOCK TABLES `TIMETABLE` WRITE;
/*!40000 ALTER TABLE `TIMETABLE` DISABLE KEYS */;
/*!40000 ALTER TABLE `TIMETABLE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TRANSACTION`
--

DROP TABLE IF EXISTS `TRANSACTION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TRANSACTION` (
  `TRANSACTION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `MONTH_PAID` varchar(20) DEFAULT NULL,
  `YEAR_PAID` mediumint(9) DEFAULT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `FEE` double DEFAULT NULL,
  `REBATE` decimal(10,0) DEFAULT '0',
  `IO` tinyint(4) DEFAULT NULL,
  `COMMENT` varchar(100) DEFAULT NULL,
  `USER_ID` bigint(20) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `PAYMENT_TYPE_ID` mediumint(9) NOT NULL,
  `EMAIL` varchar(100) DEFAULT NULL,
  `FIRST_NAME` varchar(100) DEFAULT NULL,
  `LAST_NAME` varchar(100) DEFAULT NULL,
  `PROJECT_ID` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`TRANSACTION_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `FK_TRANSACTION_PT_1` (`PAYMENT_TYPE_ID`),
  KEY `FK_PAYMENT_HIST_PJS_1` (`PROJECT_ID`),
  CONSTRAINT `FK_PAYMENT_HIST_PJS_1` FOREIGN KEY (`PROJECT_ID`) REFERENCES `PROJECT` (`PROJECT_ID`),
  CONSTRAINT `FK_TRANSACTION_PT_1` FOREIGN KEY (`PAYMENT_TYPE_ID`) REFERENCES `PAYMENT_TYPE` (`PAYMENT_TYPE_ID`),
  CONSTRAINT `FK_TRANSACTION_USER_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TRANSACTION`
--

LOCK TABLES `TRANSACTION` WRITE;
/*!40000 ALTER TABLE `TRANSACTION` DISABLE KEYS */;
/*!40000 ALTER TABLE `TRANSACTION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TUITION`
--

DROP TABLE IF EXISTS `TUITION`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TUITION` (
  `TUITION_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `DUE_DATE` date DEFAULT NULL,
  `REMIND_DATE` date DEFAULT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `TUITION_TYPE_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`TUITION_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  KEY `TUITION_TYPE_ID` (`TUITION_TYPE_ID`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TUITION`
--

LOCK TABLES `TUITION` WRITE;
/*!40000 ALTER TABLE `TUITION` DISABLE KEYS */;
/*!40000 ALTER TABLE `TUITION` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `TUITION_TYPE`
--

DROP TABLE IF EXISTS `TUITION_TYPE`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `TUITION_TYPE` (
  `TUITION_TYPE_ID` mediumint(9) NOT NULL AUTO_INCREMENT,
  `NAME` varchar(50) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`TUITION_TYPE_ID`),
  UNIQUE KEY `UNIQUE_TUITION_TYPE` (`NAME`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TUITION_TYPE`
--

LOCK TABLES `TUITION_TYPE` WRITE;
/*!40000 ALTER TABLE `TUITION_TYPE` DISABLE KEYS */;
/*!40000 ALTER TABLE `TUITION_TYPE` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `USERS`
--

DROP TABLE IF EXISTS `USERS`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `USERS` (
  `USER_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `PASSWORD` varchar(250) DEFAULT NULL,
  `FIRST_NAME` varchar(50) NOT NULL,
  `LAST_NAME` varchar(50) NOT NULL,
  `MIDDLE_NAME` varchar(50) DEFAULT NULL,
  `PIC` varchar(50) DEFAULT 'user.jpg',
  `ROLE` smallint(6) DEFAULT '1' COMMENT '1 - Admin, 2- Teacher, 3- Student, 4- Parent',
  `E_MAIL` varchar(100) DEFAULT NULL,
  `CURRENT_LOCALE` varchar(10) DEFAULT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `BIRTH_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `SEX` char(1) NOT NULL,
  `MOD_BY` bigint(20) NOT NULL DEFAULT '1',
  `PHONE` varchar(20) DEFAULT NULL,
  `ADDRESS` text,
  `CITY_RESIDENCE` varchar(150) DEFAULT NULL,
  `COUNTRY_ORIGIN` bigint(20) DEFAULT '215',
  `COUNTRY_RESIDENCE` bigint(20) DEFAULT '215',
  `ZIP_CODE` varchar(10) DEFAULT NULL,
  `STATUS` smallint(6) DEFAULT '1' COMMENT '0-Pending Approval, 1- Approved/Active, 2- Rejected, 3- Inactive/Deactivated',
  PRIMARY KEY (`USER_ID`),
  UNIQUE KEY `UNIQUE_USER` (`E_MAIL`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `USERS`
--

LOCK TABLES `USERS` WRITE;
/*!40000 ALTER TABLE `USERS` DISABLE KEYS */;
INSERT INTO `USERS` VALUES (1,'0B5181D505154EEBDCCD8C74DBD6648F','Esso',' - Admin',NULL,'user_1.jpg',1,'admin@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-04-02 21:59:32','2017-01-04 06:52:21','M',1,NULL,NULL,'Lome',215,64,NULL,1),(2,'837D9E7715A78CFE8F4455FDEEEB8A2E','Pawou Piniwe','BATANA',NULL,'user_2.jpg',2,'teacher@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-10 00:24:22','2017-01-04 06:52:21','M',1,'2672078728','13838 the lakes blvd','Lome',215,64,'78660',1),(3,'837D9E7715A78CFE8F4455FDEEEB8A2E','Meheza','Batana',NULL,'user.jpg',3,'student@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-04 09:46:48','2017-01-04 06:52:21','M',1,'+228 2222222','Tour iPNET','Lome',215,215,'05 BP 507',1),(4,'837D9E7715A78CFE8F4455FDEEEB8A2E','Kossi',' - Parent',NULL,'user.jpg',4,'parent@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-04 06:52:21','2017-01-04 06:52:21','M',1,NULL,NULL,'Lome',215,64,NULL,1),(5,'837D9E7715A78CFE8F4455FDEEEB8A2E','Meheza','BATANA',NULL,'user_5.jpg',2,'meheza.batana@ipnetexperts.com',NULL,'2017-01-08 10:02:02','2017-01-13 11:32:59','1982-12-31 05:00:00','M',1,'228 22 51 77 77','TOUR IPNET, Agbalepedo, Lossossime','Lome',215,215,'05 BP 507',0),(6,'837D9E7715A78CFE8F4455FDEEEB8A2E','Panawe','BATANADO',NULL,'user_6.jpg',2,'panawe@gmail.com',NULL,'2017-01-09 07:08:28','2017-01-10 00:25:08','1979-01-09 05:00:00','M',1,'6783145397','146 Parkstone way','Marietta',215,64,'30066',0),(7,'837D9E7715A78CFE8F4455FDEEEB8A2E','Paul','SEDJRO',NULL,'user_7.jpg',2,'paul.sedjro@ipnetexperts.com',NULL,'2017-01-09 07:24:59','2017-01-13 10:01:47','2017-01-09 07:24:59','M',1,'+228 22 51 77 77','Tour IPNET','Lome',215,215,NULL,0),(8,'837D9E7715A78CFE8F4455FDEEEB8A2E','Mawaki ','PAKOUPETE',NULL,'user_8.jpg',2,'mawaki.pakoupete@ipnetexperts.com',NULL,'2017-01-09 07:27:01','2017-01-13 08:25:27','2017-01-09 07:27:01','M',1,' +228 22 51 77 77','Tour IPNET','Lome',215,215,NULL,0),(9,'837D9E7715A78CFE8F4455FDEEEB8A2E','Patrick','BATANADO',NULL,'user_9.jpg',2,'patrick.batanado@ipnetexperts.com',NULL,'2017-01-09 07:29:45','2017-01-13 10:05:55','2017-01-09 07:29:45','M',1,'+228 22 51 77 77','Tour IPNET','Lome',215,215,NULL,0),(10,'837D9E7715A78CFE8F4455FDEEEB8A2E','Eyana','Poussoulo',NULL,'user_10.jpg',3,'panawe@yahoo.fr',NULL,'2017-01-15 08:37:20','2017-01-15 08:42:48','2017-01-15 08:37:20','M',1,'90122345','Agbalepedo','Lome',215,215,NULL,0),(11,'837D9E7715A78CFE8F4455FDEEEB8A2E','Sanda','Nabede',NULL,'user.jpg',3,'ericgbekou@hotmail.com',NULL,'2017-01-15 08:45:40','2017-01-15 08:45:40','2017-01-15 08:45:40','M',1,'23459595','Tokoin Gbadago','Lome',NULL,215,NULL,0),(12,'837D9E7715A78CFE8F4455FDEEEB8A2E','Komlavi Borel','Agbogbleamenou',NULL,'user.jpg',3,'arelboutg@gmail.com',NULL,'2017-01-15 08:56:59','2017-01-15 08:56:59','2017-01-15 08:56:59','M',1,'2672078728','13838 the lakes blvd','pflugerville',2,1,'78660',0),(13,'837D9E7715A78CFE8F4455FDEEEB8A2E','Komlan Mawunyo Samuel','HOUNLETE',NULL,'user.jpg',3,'boris.samuel@ymail.com',NULL,'2017-01-31 16:42:08','2017-01-31 16:42:08','1995-05-01 22:00:00','M',1,'98612422','kégué nétimé','Lomé',215,215,NULL,0),(14,'837D9E7715A78CFE8F4455FDEEEB8A2E','Taas','EKPAYE',NULL,'user.jpg',3,'dikysmarty@outlook.fr',NULL,'2017-02-13 11:18:46','2017-02-13 11:18:46','1995-10-31 00:00:00','M',1,'+22890913661','Agbalepedo','Lomé',215,NULL,NULL,0),(15,'837D9E7715A78CFE8F4455FDEEEB8A2E','Mayika ','WALLA ',NULL,'user.jpg',3,'mayika1er@gmail.com',NULL,'2017-02-14 00:03:05','2017-02-14 00:03:05','1994-02-02 00:00:00','M',1,'96421352','Lomé ','Hédzranawoé ',215,215,NULL,0),(16,'837D9E7715A78CFE8F4455FDEEEB8A2E','KOMLAVI LONLON','TODOE',NULL,'user.jpg',3,'love.todoe@gmail.com',NULL,'2017-02-20 22:16:37','2017-02-20 22:16:37','2017-02-20 22:16:37','M',1,'0022890958785','agoe maison TODOE 90958785','Lomé',215,215,'20BP36',0),(22,'837D9E7715A78CFE8F4455FDEEEB8A2E','Panawe','Bat',NULL,'user.jpg',3,'pbatanado@manh.com',NULL,'2017-02-27 07:03:16','2017-02-27 07:03:16','2017-02-27 07:03:16','M',1,'6783145397','123','Lome',NULL,NULL,NULL,0),(23,'837D9E7715A78CFE8F4455FDEEEB8A2E','Komi Mawuli','ASSAFOGAN',NULL,'user.jpg',3,'eliscoromeo@gmail.com',NULL,'2017-03-16 09:31:26','2017-03-16 09:31:26','2017-03-16 09:31:26','M',1,'00228 90 85 38 87','Lomé,avédji,sc 08BP:8535','Lomé',215,215,'00228',0),(24,'837D9E7715A78CFE8F4455FDEEEB8A2E','Ferdinand','BATANA',NULL,'user.jpg',2,'ferdinand.batana@ipnetexperts.Com',NULL,'2017-03-23 15:29:50','2017-03-23 15:29:50','1992-09-12 00:00:00','M',1,'92713037','Lomé Togo','Lomé',215,215,'05Bp 507',0),(25,'0E426B86E0353A823023A6982DEA287D','aa','bb',NULL,'user.jpg',2,'ramazanyas@gmail.com',NULL,'2017-03-29 08:57:17','2017-03-29 08:57:17','1985-10-10 00:00:00','M',1,'22209979','soted','lome',221,215,NULL,0),(26,'D07EF89A25E449A98E34B01CC69B29B2','Orphelie ornia','eyang ngui',NULL,'user.jpg',3,'xltinao@gmail.com',NULL,'2017-03-29 14:14:49','2017-03-29 14:14:49','2017-03-29 14:14:49','F',1,'241 02342787','PK9','Libreville',69,69,NULL,0),(27,'4479F06B34017DEB8A5AB8640127FE68','mike ','tetegan-benissan',NULL,'user.jpg',3,'idtetegan@gmail.com',NULL,'2017-03-30 08:14:20','2017-03-30 08:14:20','2017-03-30 08:14:20','M',1,'0022898119134','lomé nyekonakpobpè rue bassar','lomé',215,215,'00332',0),(28,'281F4E5294949147B35BA2794759D798','Williams Joel Alexis','Eyeang',NULL,'user.jpg',3,'Williamseyeang@gmail.com',NULL,'2017-04-05 19:16:56','2017-04-05 19:16:56','2017-04-05 19:16:56','M',1,'+24102127958','Atong-Abé','libreville',69,69,NULL,0),(29,'75897C15F6D614924A6BB419F0596CA1','Dolande Yoldi',' NZENGUI BOUKA',NULL,'user.jpg',3,'dolandebouka7@gmail.com',NULL,'2017-04-08 00:37:01','2017-04-08 00:37:01','1997-07-09 22:00:00','M',1,'+24104704061','Nzeng-Ayong','Libreville',47,69,NULL,0);
/*!40000 ALTER TABLE `USERS` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `USERS_FEEDBACK`
--

DROP TABLE IF EXISTS `USERS_FEEDBACK`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `USERS_FEEDBACK` (
  `FEEDBACK_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `SCHOOL_NAME` varchar(150) DEFAULT NULL,
  `FULL_NAME` varchar(150) DEFAULT NULL,
  `EMAIL` varchar(150) DEFAULT NULL,
  `USER_TYPE` tinyint(4) DEFAULT NULL COMMENT '0 Other, 1=Teacher, 3= Parent, 2 Student, 4 =Informaticien, 5 School personnel, 6 Investor',
  `OVERALL_RATING` tinyint(4) DEFAULT NULL,
  `INTERFACE_RATING` tinyint(4) DEFAULT NULL,
  `FUNCTIONALITY_RATING` tinyint(4) DEFAULT NULL,
  `PERFORMANCE_RATING` tinyint(4) DEFAULT NULL,
  `COST_RATING` tinyint(4) DEFAULT NULL,
  `SUPPORT_RATING` tinyint(4) DEFAULT NULL,
  `DOC_RATING` tinyint(4) DEFAULT NULL,
  `COMMENT` text,
  `USER_DETAILS` text,
  `MOD_BY` bigint(20) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`FEEDBACK_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `USERS_FEEDBACK`
--

LOCK TABLES `USERS_FEEDBACK` WRITE;
/*!40000 ALTER TABLE `USERS_FEEDBACK` DISABLE KEYS */;
/*!40000 ALTER TABLE `USERS_FEEDBACK` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `USERS_TEST`
--

DROP TABLE IF EXISTS `USERS_TEST`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `USERS_TEST` (
  `UT_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `USER_ID` bigint(20) NOT NULL,
  `TEST_ID` bigint(20) NOT NULL,
  `BEGIN_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `END_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `DURATION` mediumint(9) DEFAULT NULL,
  `RIGHT_ANSWER` mediumint(9) DEFAULT NULL,
  `WRONG_ANSWER` mediumint(9) DEFAULT NULL,
  `SCORE` mediumint(9) DEFAULT NULL,
  `COMPLETED` tinyint(4) NOT NULL DEFAULT '0' COMMENT '1= YES, 0= NO',
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`UT_ID`),
  KEY `USER_ID` (`USER_ID`),
  KEY `TEST_ID` (`TEST_ID`),
  CONSTRAINT `FK_USERS_TEST_1` FOREIGN KEY (`USER_ID`) REFERENCES `USERS` (`USER_ID`),
  CONSTRAINT `FK_USERS_TEST_2` FOREIGN KEY (`TEST_ID`) REFERENCES `TEST` (`TEST_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `USERS_TEST`
--

LOCK TABLES `USERS_TEST` WRITE;
/*!40000 ALTER TABLE `USERS_TEST` DISABLE KEYS */;
/*!40000 ALTER TABLE `USERS_TEST` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `VIDEO`
--

DROP TABLE IF EXISTS `VIDEO`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `VIDEO` (
  `VIDEO_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `LINK` varchar(200) NOT NULL,
  `VIDEO_DATE` date NOT NULL,
  `DESCRIPTION` text NOT NULL,
  `RANK` bigint(20) DEFAULT NULL,
  `STATUS` tinyint(4) DEFAULT '1',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`VIDEO_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `VIDEO`
--

LOCK TABLES `VIDEO` WRITE;
/*!40000 ALTER TABLE `VIDEO` DISABLE KEYS */;
INSERT INTO `VIDEO` VALUES (2,'o7Gd0XTK8Os','2017-01-04','Seminaire - specialisations informatiques les plus en vue',110,1,'2017-01-05 07:13:20','2017-01-07 05:51:03',1),(3,'hMXaOML3s74','2017-01-04','Vous souhaitez faire carrière en informatique, étudier l\'informatique à l’université ou dans un centre de formation professionnelle ? Cette vidéo est alors faite pour vous : elle souligne ce que vous devez savoir en vue de faire votre choix sur la spécialisation à envisager par rapport à vos objectifs',111,1,'2017-01-05 07:13:20','2017-01-07 09:07:07',1),(4,'ptmoLe6_Oh8','2017-01-03','Les formations professionnelles avancées en Informatique a IPNET EXPERTS SA',109,1,'2017-01-05 07:13:20','2017-01-07 05:51:10',1),(5,'GP47D89q1QI','2017-01-03','PROGRAMME DE FORMATION ADMINISTRATEURS RESEAUX & SYSTEMES SUR 12 MOIS',108,1,'2017-01-05 07:13:20','2017-01-07 05:51:18',1),(6,'xVtGUQKKY9M','2017-01-04','L’AFRIQUE ET LA REVOLUTION NUMERIQUE',107,1,'2017-01-05 07:13:20','2017-01-07 05:51:25',1),(7,'MWbe68uP2BI','2017-01-04','INFORMATIQUE POUR COLLEGIENS & LYCEENS',106,1,'2017-01-05 07:13:20','2017-01-07 05:51:36',1),(8,'zcJ_EIo-WSA','2017-01-04','PROJET E-GOUV AU TOGO\nInterview du DG de IPNET EXPERTS SA sur la TVT, le 10 Mai 2015: C’est quoi les Projets E-Gouvernement & E-Administration au Togo ? Quel est leur impact sur la création d\'emplois pour les jeunes ?',105,1,'2017-01-05 07:13:20','2017-01-07 05:51:43',1),(9,'kn3ANknXgdY','2017-01-04','PARC TECHNOLOGIQUE\nKONZA TECHNOLOGY CITY, KENYA\n',104,1,'2017-01-05 07:13:20','2017-01-07 05:51:50',1),(10,'2fCajrtJaVs','2017-01-04','PARC TECHNOLOGIQUE \nHOPE CITY, GHANA\n',103,1,'2017-01-05 07:13:20','2017-01-07 05:51:57',1),(11,'2Qtv6LpxaLc','2017-01-04','FORMES AU GHANA, ENTREPRENEURS AUX USA',102,1,'2017-01-05 07:13:20','2017-01-07 05:52:04',1);
/*!40000 ALTER TABLE `VIDEO` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `WEB_LINK`
--

DROP TABLE IF EXISTS `WEB_LINK`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `WEB_LINK` (
  `WEB_LINK_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `ADDRESS` varchar(100) DEFAULT NULL,
  `DESCRIPTION` text NOT NULL,
  `BEGIN_DATE` date NOT NULL,
  `END_DATE` date NOT NULL,
  `STATUS` smallint(6) DEFAULT '0',
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  PRIMARY KEY (`WEB_LINK_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `WEB_LINK`
--

LOCK TABLES `WEB_LINK` WRITE;
/*!40000 ALTER TABLE `WEB_LINK` DISABLE KEYS */;
/*!40000 ALTER TABLE `WEB_LINK` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `YEAR_SUMMARY`
--

DROP TABLE IF EXISTS `YEAR_SUMMARY`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `YEAR_SUMMARY` (
  `SUMMARY_ID` bigint(20) NOT NULL AUTO_INCREMENT,
  `STUDENT_ID` bigint(20) NOT NULL,
  `LEVEL_ID` mediumint(9) NOT NULL,
  `CLASS_NAME` varchar(50) NOT NULL,
  `GRADE_NAME` varchar(50) DEFAULT NULL,
  `RANK_NBR` int(11) NOT NULL,
  `MARK` double NOT NULL,
  `STATUS` tinyint(4) NOT NULL,
  `NBR_STUDENT` int(11) NOT NULL,
  `MOD_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `CREATE_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `DECISION` varchar(50) DEFAULT NULL,
  `COMMENT` text,
  PRIMARY KEY (`SUMMARY_ID`),
  UNIQUE KEY `UQ_YEAR_SUMMARY_1` (`SCHOOLYEAR_ID`,`CLASS_NAME`,`STUDENT_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `YEAR_SUMMARY`
--

LOCK TABLES `YEAR_SUMMARY` WRITE;
/*!40000 ALTER TABLE `YEAR_SUMMARY` DISABLE KEYS */;
/*!40000 ALTER TABLE `YEAR_SUMMARY` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2017-04-07 20:54:15
