-- MySQL dump 10.13  Distrib 5.5.52, for Linux (x86_64)
--
-- Host: 574269bd2d527171b900010c-softsys.rhcloud.com    Database: ipnet
-- ------------------------------------------------------
-- Server version	5.5.52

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
INSERT INTO `COLLEGE` VALUES (1,'Network Engineering and Security','<p>BAC</p>','<p>700 000 CFA</p>',3,'college_1.jpg',30,'2017-01-04 06:52:21','<p><span style=\"background-color: rgb(255, 255, 255);\">A&nbsp;</span><strong style=\"background-color: rgb(255, 255, 255);\">network security engineer</strong><span style=\"background-color: rgb(255, 255, 255);\">&nbsp;is involved in the provisioning, deployment, configuration, and administration of many different pieces of&nbsp;</span><strong style=\"background-color: rgb(255, 255, 255);\">network</strong><span style=\"background-color: rgb(255, 255, 255);\">- and&nbsp;</span><strong style=\"background-color: rgb(255, 255, 255);\">security</strong><span style=\"background-color: rgb(255, 255, 255);\">-related hardware and software. These include firewalls, routers, switches, various</span><strong style=\"background-color: rgb(255, 255, 255);\">network</strong><span style=\"background-color: rgb(255, 255, 255);\">&nbsp;monitoring tools, and VPNs (virtual private&nbsp;</span><strong style=\"background-color: rgb(255, 255, 255);\">networks</strong><span style=\"background-color: rgb(255, 255, 255);\">).</span></p>','2017-01-04 06:52:21','2017-01-04 09:43:06',1),(2,'Computer Science','<p>BAC</p>','<p>650 000 par an</p>',3,'college_2.jpg',33,'2017-01-04 06:52:21','<p><strong style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">Computer science</strong><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;is the study of the theory, experimentation, and engineering that form the basis for the design and use of&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computer\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computers</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">. It is the scientific and practical approach to&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computation\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computation</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;and its applications and the systematic study of the feasibility, structure, expression, and mechanization of the methodical&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Procedure_(computer_science)\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">procedures</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;(or&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Algorithm\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">algorithms</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">) that underlie the acquisition, representation, processing, storage, communication of, and access to&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Information\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">information</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">. An alternate, more succinct definition of computer science is the study of automating algorithmic processes that scale. A&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computer_scientist\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computer scientist</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;specializes in the theory of computation and the design of computational systems.</span><a href=\"https://en.wikipedia.org/wiki/Computer_science#cite_note-1\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\"><sup>[1]</sup></a></p><p><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">Its fields can be divided into a variety of theoretical and&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Practical_disciplines\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">practical disciplines</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">. Some fields, such as&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computational_complexity_theory\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computational complexity theory</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;(which explores the fundamental properties of&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computational_problem\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computational</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;and intractable problems), are highly abstract, while fields such as&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computer_graphics_(computer_science)\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computer graphics</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;emphasize real-world visual applications. Other fields still focus on challenges in implementing computation. For example,&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Programming_language_theory\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">programming language theory</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;considers various approaches to the description of computation, while the study of&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computer_programming\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">computer programming</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;itself investigates various aspects of the use of&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Programming_language\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">programming language</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;and&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Complex_systems\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">complex systems</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">.&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Human%E2%80%93computer_interaction\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">Human–computer interaction</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;considers the challenges in making computers and computations useful, usable, and&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Computer_accessibility\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">universally accessible</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">&nbsp;to&nbsp;</span><a href=\"https://en.wikipedia.org/wiki/Human\" target=\"_blank\" style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">humans</a><span style=\"color: rgb(37, 37, 37); background-color: rgb(255, 255, 255);\">.</span></p><p><br></p>','2017-01-04 06:52:21','2017-01-04 09:43:18',1),(3,'Information Technology','<p>BAC</p>','<p>750 par an</p>',3,'college_3.jpg',30,'2017-01-04 06:52:21','<p><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">Information technology (IT) is the use of any computers, storage, networking and other physical devices, infrastructure and processes to create, process, store, secure and exchange all forms of electronic data.</span></p><p><br></p><p><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">Typically, IT is used in the context of enterprise operations as opposed to personal or entertainment technologies. The commercial use of IT encompasses both computer technology and telephony.</span></p><p><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">The term information technology was coined by the&nbsp;</span><em style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">Harvard Business Review</em><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">, in order to make a distinction between purpose-built machines designed to perform a limited scope of functions and general-purpose computing machines that could be programmed for various tasks. As the IT industry evolved from the mid-20th&nbsp;century, it encompassed&nbsp;</span><a href=\"http://whatis.techtarget.com/definition/transistor\" target=\"_blank\" style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">transistors</a><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">&nbsp;and&nbsp;</span><a href=\"http://whatis.techtarget.com/definition/integrated-circuit-IC\" target=\"_blank\" style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">integrated circuits</a><span style=\"color: rgb(108, 108, 108); background-color: rgb(255, 255, 255);\">&nbsp;-- computing capability advanced while device cost and energy consumption fell lower, a cycle that continues today when new technologies emerge.</span></p><h3><strong style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">IT software and hardware</strong></h3><p><br></p><p><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">IT includes several layers of physical equipment (</span><a href=\"http://searchnetworking.techtarget.com/definition/hardware\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">hardware</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">), virtualization and management or automation tools, operating systems and applications (</span><a href=\"http://searchsoa.techtarget.com/definition/software\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">software</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">) used to perform essential functions. User devices, peripherals and software, such as laptops, smartphones or even recording equipment, can be included in the IT domain. IT can also refer to the architectures, methodologies and regulations governing the use and storage of data.</span></p><p>Business applications include databases like&nbsp;<a href=\"http://searchsqlserver.techtarget.com/definition/SQL-Server\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">SQL Server</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">, transactional systems such as real-time order entry, email servers like&nbsp;</span><a href=\"http://searchexchange.techtarget.com/definition/Exchange\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">Exchange</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">, Web servers like Apache,&nbsp;</span><a href=\"http://searchcrm.techtarget.com/definition/CRM\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">customer relationship management</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;and&nbsp;</span><a href=\"http://searchsap.techtarget.com/definition/ERP\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">enterprise resource planning</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;systems. These applications execute programmed instructions to manipulate, consolidate, disperse or otherwise affect data for a business purpose.</span></p><p>Computer servers run business applications. Servers interact with&nbsp;<a href=\"http://searchnetworking.techtarget.com/definition/client-server\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">client</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;users and other servers across one or more business&nbsp;</span><a href=\"http://searchnetworking.techtarget.com/definition/network\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">networks</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">. Storage is any kind of technology that holds information as data. Information can take any form including file data, multimedia,&nbsp;</span><a href=\"http://searchunifiedcommunications.techtarget.com/definition/Telephony\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">telephony</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;data and Web data, data from sensors or future formats. Storage includes volatile&nbsp;</span><a href=\"http://searchmobilecomputing.techtarget.com/definition/RAM\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">random access memory</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;(RAM) as well as non-volatile&nbsp;</span><a href=\"http://searchstorage.techtarget.com/definition/tape-drive\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">tape</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">,&nbsp;</span><a href=\"http://searchstorage.techtarget.com/definition/hard-disk\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">hard disk</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;and&nbsp;</span><a href=\"http://searchstorage.techtarget.com/definition/solid-state-drive\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">solid-state flash</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;drives.</span></p><p>IT architectures have evolved to include&nbsp;<a href=\"http://searchservervirtualization.techtarget.com/definition/virtualization\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">virtualization</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">&nbsp;and&nbsp;</span><a href=\"http://searchcloudcomputing.techtarget.com/definition/cloud-computing\" target=\"_blank\" style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">cloud computing</a><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">, where physical resources are abstracted and pooled in different configurations to meet application requirements. Clouds may be distributed across locations and shared with other IT users, or contained within a corporate data center, or some combination of both deployments.</span></p><h3><strong style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">IT education and job functions</strong></h3><p><br></p><p><span style=\"background-color: rgb(255, 255, 255); color: rgb(50, 50, 50);\">A team of administrators and other technical staffers deploy and manage the company\'s IT infrastructure and assets. IT teams depend on a wide range of specialized information and technology skills and knowledge to support equipment, applications and activities. Third-party contractors and IT vendor support personnel augment the IT team.</span></p><p><br></p>','2017-01-04 06:52:21','2017-01-04 09:56:51',1),(4,'Cyber Security','<p>BAC C ou D</p>','<p>700 000 CFA payable en plusieurs tranches</p>',3,'college_4.jpg',30,'2017-01-04 06:52:21','<p><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Cybersecurity is the body of technologies, processes and practices designed to protect networks, computers, programs and data from attack, damage or unauthorized access. In a computing context,&nbsp;</span><a href=\"http://searchsecurity.techtarget.com/definition/security\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">security</a><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">&nbsp;includes both&nbsp;cybersecurity&nbsp;and physical security.</span></p><p>Ensuring cybersecurity requires coordinated efforts throughout an information system. Elements of cybersecurity include:</p><ul><li><a href=\"http://searchsoftwarequality.techtarget.com/definition/application-security\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Application security</a></li><li><a href=\"http://searchsecurity.techtarget.com/definition/information-security-infosec\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Information security</a></li><li><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Network security</span></li><li><a href=\"http://searchenterprisewan.techtarget.com/definition/disaster-recovery-plan\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Disaster recovery</a><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">&nbsp;/&nbsp;</span><a href=\"http://searchdisasterrecovery.techtarget.com/definition/business-continuity-action-plan\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">business continuity planning</a></li><li><a href=\"http://searchcompliance.techtarget.com/definition/OPSEC-operational-security\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">Operational security</a></li><li><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">End-user education</span></li></ul><p><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">One of the most problematic elements of cybersecurity is the quickly and constantly evolving nature of security risks. The traditional approach has been to focus most resources on the most crucial system components and protect against the biggest known threats, which necessitated leaving some less important system components undefended and some less dangerous risks not protected against. Such an approach is insufficient in the current environment. Adam Vincent, CTO-public sector at Layer 7 Technologies (a security services provider to federal agencies including Defense Department organizations), describes the problem:</span></p><blockquote class=\"ql-align-justify\"><em style=\"color: rgb(51, 51, 51); background-color: rgb(255, 255, 255);\">\"The threat is advancing quicker than we can keep up with it. The threat changes faster than our idea of the risk. It\'s no longer possible to write a large white paper about the risk to a particular system. You would be rewriting the white paper constantly...\"</em></blockquote><p><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">To deal with the current environment, advisory organizations are promoting a more proactive and adaptive approach. The National Institute of Standards and Technology (</span><a href=\"http://searchsoftwarequality.techtarget.com/definition/NIST\" target=\"_blank\" style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">NIST</a><span style=\"color: rgb(0, 0, 0); background-color: rgb(255, 255, 255);\">), for example, recently issued updated guidelines in its risk assessment framework that recommended a shift toward continuous monitoring and real-time assessments.</span></p><p>According to Forbes, the global cybersecurity&nbsp;market reached $75 billion for 2015&nbsp;and is expected to hit $170 billion&nbsp;in 2020.</p>','2017-01-04 06:52:21','2017-01-04 09:40:15',1);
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
INSERT INTO `CONFIGURATION` VALUES (1,'ORG_EMAIL','arelboutg@gmail.com','String','E-MAIL','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(2,'ORG_SMTP','smtp.gmail.com','String','SMTP','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(3,'ORG_WEBSITE','www.ipnetuniversity.com','String','Web site','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(4,'ORG_EMAIL_PASSWORD','arelboutg123','String','E-MAIL PASSWORD','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(5,'ORG_NAME','IPNET UNIVERSITY.','String','Nom de l\'organisation','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(6,'ORG_ADDRESS','123 Avenue Akei, Lome, Togo.','String','Adresse de l\'organisation','2017-01-04 06:52:21','2017-01-04 06:52:21',1);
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
  PRIMARY KEY (`COURSE_ID`),
  UNIQUE KEY `IX_COURSE_1` (`TEACHER_ID`,`CLASS_ID`,`SUBJECT_ID`,`BEGIN_DATE`),
  KEY `SUBJECT_ID` (`SUBJECT_ID`),
  KEY `CLASS_ID` (`CLASS_ID`),
  KEY `TEACHER_ID` (`TEACHER_ID`),
  CONSTRAINT `FK_COURSE_2` FOREIGN KEY (`SUBJECT_ID`) REFERENCES `SUBJECT` (`SUBJECT_ID`),
  CONSTRAINT `FK_COURSE_3` FOREIGN KEY (`CLASS_ID`) REFERENCES `CLASS` (`CLASS_ID`),
  CONSTRAINT `FK_COURSE_4` FOREIGN KEY (`TEACHER_ID`) REFERENCES `TEACHER` (`TEACHER_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `COURSE`
--

LOCK TABLES `COURSE` WRITE;
/*!40000 ALTER TABLE `COURSE` DISABLE KEYS */;
INSERT INTO `COURSE` VALUES (2,3,NULL,1,1,6,'1969-12-31','1969-12-31','2017-01-07 17:16:55','2017-01-08 15:29:09',1),(3,2,NULL,2,1,20,NULL,NULL,'2017-01-07 17:21:48','2017-01-07 17:21:48',1),(4,4,NULL,1,1,10,'1969-12-31','1969-12-31','2017-01-07 17:44:12','2017-01-08 15:33:15',1),(5,5,NULL,1,1,6,'1969-12-31','1969-12-31','2017-01-07 17:45:19','2017-01-08 15:33:45',1),(6,6,NULL,1,1,6,'1969-12-31','1969-12-31','2017-01-07 17:46:06','2017-01-08 15:34:06',1),(8,8,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:47:23','2017-01-08 15:40:20',1),(9,9,NULL,1,1,4,'1969-12-31','1969-12-31','2017-01-07 17:48:00','2017-01-08 15:40:40',1),(10,10,NULL,1,1,8,'1969-12-31','1969-12-31','2017-01-07 17:48:39','2017-01-08 15:37:05',1),(11,11,NULL,9,1,8,'1969-12-31','1969-12-31','2017-01-07 17:49:07','2017-01-08 15:44:39',1),(12,12,NULL,3,1,6,NULL,NULL,'2017-01-07 18:13:45','2017-01-07 18:13:45',1),(13,13,NULL,3,1,6,NULL,NULL,'2017-01-07 18:19:19','2017-01-07 18:19:19',1),(14,14,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:20:02','2017-01-07 18:20:02',1),(15,14,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:20:02','2017-01-07 18:20:02',1),(16,15,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:20:40','2017-01-07 18:20:40',1),(17,16,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:21:24','2017-01-07 18:21:24',1),(18,17,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:22:16','2017-01-07 18:22:16',1),(19,18,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:23:02','2017-01-07 18:23:02',1),(20,19,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:24:47','2017-01-07 18:24:47',1),(21,20,NULL,3,NULL,6,NULL,NULL,'2017-01-07 18:30:26','2017-01-07 18:30:26',1),(22,21,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:31:32','2017-01-07 18:31:32',1),(23,22,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:33:18','2017-01-07 18:33:18',1),(24,23,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:53:31','2017-01-07 18:53:31',1),(25,24,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:54:11','2017-01-07 18:54:11',1),(26,25,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:54:45','2017-01-07 18:54:45',1),(27,26,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:55:07','2017-01-07 18:55:07',1),(28,27,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:57:13','2017-01-07 18:57:13',1),(29,28,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:59:09','2017-01-07 18:59:09',1),(30,29,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:59:34','2017-01-07 18:59:34',1),(31,30,NULL,8,NULL,6,NULL,NULL,'2017-01-07 18:59:59','2017-01-07 18:59:59',1),(32,15,NULL,1,NULL,8,'1969-12-31','1969-12-31','2017-01-08 15:27:36','2017-01-08 15:48:52',1),(33,2,NULL,1,NULL,4,NULL,NULL,'2017-01-08 15:32:20','2017-01-08 15:32:20',1),(34,16,NULL,1,NULL,4,NULL,NULL,'2017-01-08 15:36:40','2017-01-08 15:36:40',1),(35,15,NULL,1,NULL,8,NULL,NULL,'2017-01-08 15:39:33','2017-01-08 15:39:33',1);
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
INSERT INTO `EVENT` VALUES (4,'DG IPNET, invité de la TVT, Emission IDEES','2016-12-04 16:42:00','2016-12-04 16:42:00',NULL,1,'TVT, TELEVISION TOGOLAISE','LOME','2017-01-08 16:44:04','2017-01-08 16:44:04',1),(5,'DP IPNET, invité du Journal du Dimanche','2016-12-04 16:43:00','2016-12-04 16:43:00',NULL,1,'TVT, TELEVISION TOGOLAISE','Lome','2017-01-08 16:44:57','2017-01-08 16:44:57',1),(6,'Séminaire à AGORA SENGHOR','2016-11-19 16:44:00','2016-11-19 16:44:00',NULL,1,'AGORA SENGHOR','Lome','2017-01-08 16:45:54','2017-01-08 16:45:54',1),(7,'Présentation au Collège NDE','2017-01-10 16:45:00','2017-01-10 16:45:00',NULL,1,'Collège NDE','Lome','2017-01-08 16:46:38','2017-01-08 16:47:37',1);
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
  PRIMARY KEY (`LEVEL_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `LEVELS`
--

LOCK TABLES `LEVELS` WRITE;
/*!40000 ALTER TABLE `LEVELS` DISABLE KEYS */;
INSERT INTO `LEVELS` VALUES (1,'Cyber Security - 1ERE ANNEE','2017-01-04 06:52:21','2017-01-08 15:08:13',1),(2,'Cyber Security 2EME ANNEE','2017-01-04 06:52:21','2017-01-08 14:59:16',1),(3,'Network Engineering and Security - 3EME ANNEE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(4,'Computer Science - 3EME ANNEE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(5,'Information Technology - 3EME ANNEE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(6,'Cyber Security - 3EME ANNEE','2017-01-04 06:52:21','2017-01-04 06:52:21',1),(7,'Information Technologie - 1ERE ANNEE','2017-01-08 14:56:45','2017-01-08 15:07:07',1),(8,'Computer Science - 1ERE ANNEE','2017-01-08 14:57:24','2017-01-08 15:03:52',1),(9,'Network Engineering - 1ERE ANNEE','2017-01-08 14:58:29','2017-01-08 15:03:04',1),(10,'Cyber Security 2EME ANNEE','2017-01-08 14:59:40','2017-01-08 14:59:40',1),(11,'Information Technologie - 2EME ANNEE','2017-01-08 15:00:30','2017-01-08 15:00:30',1),(12,'Ccomputer Science 2EME ANNEE','2017-01-08 15:01:01','2017-01-08 15:01:01',1),(13,'Network Engineering 2EME ANNEE','2017-01-08 15:01:55','2017-01-08 15:01:55',1);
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
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `LEVEL_COLLEGE`
--

LOCK TABLES `LEVEL_COLLEGE` WRITE;
/*!40000 ALTER TABLE `LEVEL_COLLEGE` DISABLE KEYS */;
INSERT INTO `LEVEL_COLLEGE` VALUES (1,1,1,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(2,2,1,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(3,3,1,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(4,4,1,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(5,1,2,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(6,2,2,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(7,3,2,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(8,4,2,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(9,1,3,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(10,2,4,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(11,3,5,'2017-01-04 06:52:21','2017-01-04 06:52:21',1),(12,4,6,'2017-01-04 06:52:21','2017-01-04 06:52:21',1);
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
  `EXAM_ID` mediumint(9) NOT NULL,
  `ENROLLMENT_ID` mediumint(9) NOT NULL,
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
  CONSTRAINT `FK_MARKS_1` FOREIGN KEY (`EXAM_ID`) REFERENCES `EXAM` (`EXAM_ID`),
  CONSTRAINT `FK_MARKS_2` FOREIGN KEY (`ENROLLMENT_ID`) REFERENCES `SENROLLMENT` (`ENROLLMENT_ID`),
  CONSTRAINT `FK_MARKS_3` FOREIGN KEY (`GRADE_ID`) REFERENCES `GRADE` (`GRADE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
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
INSERT INTO `NEWS` VALUES (1,'Brillant parcours de Hilda vers le CCIE R&S','2017-01-04','<p class=\"ql-align-justify\"><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">J’ai l’honneur de recevoir pour ce premier entretien sur notre blog une «&nbsp;dame de fer&nbsp;» hors du commun. Tout le plaisir est pour moi de vous offrir cet intéressant entretien avec&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda Attangueur CCIE R&amp;S N°17897</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">. Vous y apprendrez comment Hilda s’y ai pris pour concrétiser son brillant parcours jusqu’au Cisco Certified Internetwork Expert (CCIE).</span></p><p class=\"ql-align-justify\">Vous pouvez écouter le fichier MP3 directement depuis le blog ou le télécharger en suivant le lien ci-dessus.</p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\"><em>Transcription texte de l’audio</em></strong></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Bonjour, je suis avec Hilda Attangueur pour un entretien sur son brillant parcours d’ingénieur Cisco. Hilda est CCIE routing and switching N°17897. Je suis tombé dans mes lectures sur son palmarès et elle a bien voulu nous accorder cet entretien pour parler de son brillant parcours. Bonjour Hilda, pouvez-vous vous présenter un peu, votre parcours jusqu’au CCIE Cisco&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je m’appelle Braun Hilda, Ngum Attangueur, je suis camerounaise. Je suis né et j’ai grandi au Cameroun. J’ai fait après le Lycée, un an à l’école Polytechnique de Yaoundé, année après laquelle j’ai bénéficié d’une bourse Sino – Camerounaise qui m’a amené à l’université de&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\"><em>&nbsp;Jilin</em></strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">, a Changchun au&nbsp;nord-est de la Chine pour étudier l’informatique. Après une année de langue, j’ai entamé mon cursus universitaire de quatre ans pour obtenir mon bachelor. J’ai voulu parallèlement à l’université, faire des certifications afin de me préparer à la vie d’entreprise. J’avais choisi les certifications Microsoft pour commencer. Un jour je m’étais rendu à Pékin pour visiter des amis et faire du book shopping comme j’en raffolais. J’y ai alors rencontré un ami camerounais qui était venu à Pékin pour son lab Cisco. C’est lui qui m’a parlé de Cisco et ses certifications, j’avais même déjà acheté les livres pour préparer le MCSE (Microsoft Certified Systems Engineer). Il m’avait fait comprendre que les certifications Microsoft ne payent pas autant que celles de Cisco. J’ai alors acheté les bouquins Cisco également et m’y suis mis. Pendant les vacances d’été 2005, je suis descendu sur&nbsp;</span><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;Wuhan</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;où j’ai suivi des cours Cisco et passé mon CCNA avec des labs disponible aux étudiants pour la pratique. J’ai fait le tout en deux semaines puisque je me préparais déjà depuis l’université. Après ma dernière année de Bachelor, je suis allez à Guangzhou au Sud de la Chine&nbsp;pour continuer au CCNP. J’y ai alors rencontré un ghanéen qui venait pour son lab et qui m’avait beaucoup encouragé à continuer au CCIE. J’ai alors suivi ses conseils et à la fin de ma préparation du CCNP, j’ai demandé conseil à mon professeur qui m’a conseillé d’étudier encore plus pour directement passer l’examen écrit du CCIE.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai lu sur le net que vous avez décliné la bourse de l’université pour le master au profit du CCIE, dites-moi, ce choix n’a pas été difficile à faire&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Ce choix a été évident pour moi, je ne voulais vraiment pas après cinq années passées à l’université continuer avec un master sans vraiment savoir qu’est-ce que cela m’apportera à la fin. J’avais toujours eu une passion pour la programmation que je faisais déjà au lycée avant d’aller en Chine, mais je me suis rendu compte qu’à l’université, on passait trop de temps des théories monstres qui nous prennent la tête pendant des jours. Moi j’aime faire la fête et ne me vois pas tout à fait la dedans, j’ai alors décidé de me consacrer aux réseaux. J’ai vraiment aimé les cours Cisco quand j’ai commencé. C’est beaucoup moins théorique en ce sens que tu fais les manipulations et tu vois les résultats concrets. J’ai alors décidé de décliner la bourse de trois ans du master pour me consacrer aux certifications Cisco.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Le cycle professionnel routing and switching faisait combien d’examen quand vous l’aviez passé&nbsp;? C’est trois examens actuellement si je ne me trompe.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Les examens du cycle pro routing and switching étaient quatre dans le temps, mais je ne les ai pas passé séparément. J’ai étudié normalement pour la préparation des quatre et ai continué après pour passer directement le CCIE written (écrit). Mon professeur me l’avait conseillé ainsi pour économiser de l’argent puisque j’étais encore étudiant.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Cumuler ces quatre modules du CCNP jusqu’au CCIE n’a pas été difficile&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si, c’était tellement difficile. J’ai lu les deux volumes du livre IP Fondamentals du début jusqu’à la fin trois fois. Je m’occupais essentiellement à cela dans la journée et les soirs je donnais des cours de CCNA.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si je comprends bien, durant toute votre préparation du cycle pro, vous n’avez pas un travail qui vous mettait en contact avec les équipements Cisco au quotidien. Les gens disent souvent que c’est toujours plus avantageux d’être avec les équipements au quotidien.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda&nbsp;</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">: Non, pas du tout, J’avais accès à un grand labo équipé de plus de 20 routeurs, plus de 32 switchs, avec plein d’autres équipements qui appartenait à l’académie et j’avais l’accès libre. J’y étais presque tous les jours. Cela me donnait l’occasion de pratiquer tout ce que je lis.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: pensez-vous que si ce n’était pas en Chine mais au Cameroun, vous auriez eu accès à un labo pareil pour votre préparation&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Non pas du tout, quand j’étais rentré au Cameroun en 2007, j’avais un projet de mettre en place un labo, il est toujours d’actualité ce projet et j’y travaille toujours. J’ai souvent rencontré au Cameroun des gens qui sont très bien en théories, mais la pratique ne suit pas toujours. Même en utilisant les outils de simulation, ce n’est pas toujours évident. J’avais eu accès à un labo purement Cisco à l’académie, cela m’a permis de bien me former sur les équipements Cisco, mais mon premier job au Nigéria, je devais travailler sur le call center de Virgin Nigéria et là encore j’ai été confronté à beaucoup d’autres équipements d’autres constructeurs autre que Cisco. Donc si moi qui avais accès à un labo aussi grand ai été confronté à une telle difficulté en entreprise, qu’en serait-il pour quelqu’un qui n’a pas fait de lab du tout durant sa formation.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Revenons maintenant à la préparation du CCIE, je vous avais un peu interrompu avec d’autres questions, tellement c’était intéressant.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai effectué la préparation de mon CCIE à Guangzhou. Le labo où je faisais ma préparation était souvent beaucoup sollicité dans la journée. La plupart des machines en bon état de marche sont occupées. Cette situation m’obligeait à plutôt travailler la nuit et me reposer dans la journée. J’ai travaillé comme cela pendant 6 à 7 mois.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Si vous devez faire une estimation, vous consacriez combien d’heure aux labs en une journée durant cette phase de préparation&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je dormais environs 5 heures par jour, je consacrais une partie de mon temps aux cours CCNA que je donnais. En moyenne, je consacrais environs 12 heures aux labs durant la phase de préparation. Ces 12 heures par jour sont sans relâche, je n’avais même pas le temps de sortir manger quelque chose pendant&nbsp;quelques minutes et revenir. Je n’étais surtout pas seule, il y avait beaucoup d’autres jeunes chinois autant inspirés. Il y avait donc toujours quelqu’un pour filer un coup de main en cas de besoin.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Après la préparation, où avez-vous passé l’examen écrit du CCIE&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;:&nbsp;je l’ai fait à Guangzhou, en Chine. On était à trois à l’avoir fait, on s’attendait à ce que cela soit très difficile, mais on a pu le passer facilement. Ceci parce qu’on avait déjà beaucoup travaillé pendant plusieurs semaines. Jusque-là c’était encore le début, puisque le vrai challenge commençait avec la préparation du lab. On veillait beaucoup avec plein de scénarios de lab à faire.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: La préparation du lab CCIE, vous l’avez fait en combien de temps&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: J’ai fait le tout en un an, la préparation du written et du lab. La préparation du lab a duré environs 6 mois.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Dites-nous un peu comment s’est passé le voyage à Dubaï, les 8 heures de lab&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Après la préparation, quand le professeur juge que vous êtes prêt pour le lab, il dit toujours de ne pas compter sur le succès. D’habitude le premier essai permet de se familiariser à la façon dont les choses se passent. Quand je partais, je me suis mis dans la tête d’aller donner 1500 USD à Cisco. Il y avait un chinois qui planchait à Pékin, un autre qui voyageait aux états unis et moi j’ai choisi Dubaï. J’y suis allé trois jours avant le lab histoire de me familiariser à l’environnement. J’y avais rencontré un gars qui a fait l’examen 7 fois avant de passer, je me suis alors mis dans la tête que je donnerai le meilleur de moi-même et on verra bien le résultat. Ce qui m’a aussi beaucoup aidé, c’est la manière d’étudier des chinois, ils se donnent à fond quand ils veulent faire quelque chose. Durant cette phase de préparation, j’avais complètement oublié mes plaisirs pour m’y consacrer entièrement. Je ne voyais pratiquement plus mes amis, il y en avait qui croyaient que j’avais quitté la Chine. Le jour de l’examen, j’étais un peu toujours tendu au début. J’avais beaucoup de pression genre, tous les sacrifices que j’ai fait, j’étais la première femme Camerounaise à en arriver là et&nbsp;plein d’autres… Durant mon lab, j’ai tout fait jusqu’à un moment où je n’arrivais pas à pinguer un backbone, j’ai tout essayé sans succès. J’étais alors demandé à l’instructeur qui nous assistait si je suis obligé de pouvoir pinguer le backbone, il a commencé à rigoler et m’a dit que c’est obligatoire. Une fois de retour sur mon lab, j’avais commencé à un peu paniquer. J’ai essayé de me calmer et ai commencé à revoir mes configurations ligne par ligne, cela m’a permis de déceler à quel niveau se trouvait l’erreur et mon ping est passé.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Comment vous sentiez-vous dans l’attente des résultats&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: L’instructeur nous avait déjà expliqué comment se fera la correction. Il y a un script automatique qui corrige le lab d’abord, ce n’est que lorsque a plus de&nbsp;60% à la correction du script que l’instructeur va revoir le travail réalisé. Ceci&nbsp;pour voir s’il n’y a pas des erreurs que le script a laissé passer. Si après la correction du script, vous avez moins de 60%, ils ne regardent même pas. A la fin de l’examen, j’étais vraiment épuisé. Une fois rentré là où je logeais à Dubaï, j’avais voulu envoyer un mail à mon professeur et à mes amis pour leur annoncer que j’ai fini l’examen et que je vais pouvoir me reposer. Dès que j’ouvre ma boîte, je vois un mail de Cisco. J’ai alors refermé le mail d’abord. J’ai laissé carrément l’ordinateur pour regarder la télé pendant un moment. Après, je me suis décidé à l’ouvrir. Dès que j’ai cliqué sur le mail et ai vu «&nbsp;Congratulation&nbsp;» au début, je n’ai même plus pris la peine de lire le reste. J’ai sauté de joie. C’est deux jours après qu’un ami me demanda mon N° CCIE que je suis revenu ouvrir le mail pour le vérifier. Tellement j’étais contente de pouvoir réussir mon CCIE et surtout la première fois. J’ai automatiquement eu deux propositions de travail juste après avoir validé mon lab.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: C’était en quelle année l’aviez-vous passé votre CCIE&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Je l’ai passé le 5 mai 2007</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Comment vous arrangez-vous pour les recertifications depuis&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Cela ne pose pas de problème puisque je travaille beaucoup sur des équipements Cisco. La première recertifications, je l’ai faite pendant que je travaillais sur un réseau de plus de 70 sites. Par contre pour la deuxième fois, j’ai préféré passer l’examen écrit du CCIE Security au lieu de reprendre encore le CCIE Routing and Switching. Je suis donc en train de me préparer actuellement pour le lab security. Toute fois ce n’est plus aussi évident d’avoir le temps pour la préparation puisque j’ai beaucoup&nbsp;de responsabilités au travail et je fais beaucoup plus de consultation à présent, je n’ai donc plus trop la main dans le cambouis.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Que conseillerez-vous aujourd’hui à quelqu’un qui a fait un CCNA et qui cherche à s’orienter, du R&amp;S, Security, voice, Wireless&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Tout dépend de qui le passionne vraiment. Le CCNA donne déjà les bonnes bases sur les réseaux, après c’est mieux de faire directement le CCNP. Une fois le CCNP obtenu, on peut maintenant faire un choix. Je prends l’exemple d’un spécialiste Voice qui déploie son réseau, la plupart des problèmes qu’il aura seront liés à l’infrastructure, de connexion ou de design du réseau. S’il n’a pas une bonne base en réseau, il aura toujours besoin d’un spécialiste R&amp;S pour venir le dépanner. Même si la personne ne passe pas le CCNP, c’est toujours mieux qu’il ait une bonne connaissance des réseaux professionnels. En regardant sur le marché, c’est Voice qui est en tête. Le R&amp;S n’est plus quelque chose de spécial puisque les gens sont nombreux à l’avoir. La sécurité aussi a du succès actuellement.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Parlez-nous un peu de votre première opportunité après le CCIE.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Avant de passer le CCIE, j’avais déjà quelques petits jobs en Chine. De retour de Dubaï, je me suis donné un mois de repos et ai repris mon travail à l’académie après. Je formais les ingénieurs qui venaient en formation à l’académie, mais j’attendais une bonne occasion pour rentrer chez moi. Ils voulaient ouvrir entre temps une nouvelle académie que je vais gérer, mais avant la concrétisation du projet, j’avais eu une opportunité de travail au Nigéria. Je voulais vraiment revenir en Afrique.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: N’aviez-vous pas peur une fois revenu en Afrique de ne pas avoir la possibilité d’exploiter toutes ces technologies que vous avez acquis&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: L’Afrique comme je le dis toujours est un virgin land (terrain vierge) et c’est à nous de revenir y déployer ces technologies qu’on a acquis ailleurs. Mon but a toujours été de retourner chez moi après la formation. J’étais aussi en discussion avec MTN au Cameroun qui voulait aussi m’embaucher, mais je ne voulais pas non plus. J’ai lu «&nbsp;Rich Dad Poor Dad&nbsp;» de Robert T Kiyosaki et essayais toujours de suivre ses conseils. On apprend beaucoup plus vite dans les petites sociétés que dans les grosses. On y a souvent beaucoup de responsabilités qui vous permettent de vite évoluer. J’ai alors choisi une startup à Lagos. Le gars aussi était un CCIE vraiment bon, il était consultant chez Barclays. Quand bien même tout le monde avait peur du Nigéria, j’ai pris le risque d’y aller. J’ai rejoint Lagos en novembre 2007. Pour MTN au Cameroun, ce n’était pas du consulting, j’allais être technicien dans un Datacenter. Mon séjour à Lagos m’a permis d’apprendre énormément de nouvelles choses. En 8 mois environs, j’ai travaillé avec 7 à 8 grandes sociétés avec plusieurs sites à travers le Nigéria. J’ai rejoint après&nbsp;Quanteq à Abuja. J’y avais géré un grand projet d’interconnexion des services publics, déploiement d’un Datacenter et même du dimensionnement de power system. Je travaillais plus en qualité de gestionnaire de projet mais je faisais aussi les configurations liées à la sécurité. Globalement, j’ai fait plus de trois ans au Nigéria. Cela fait un an que je suis venu au Cameroun, mais je vais encore retourner au Nigéria d’ici peu. Il y a beaucoup plus de compétition et de challenges qui poussent à toujours apprendre et à s’améliorer.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: En fonction de vos expériences et de tout le parcours que vous avez fait, comment pensez-vous que quelqu’un qui travaille et qui prépare des certifications parallèlement doit s’y prendre pour y arriver&nbsp;?</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Actuellement, je fais exactement la même chose. Tout en travaillant, je me prépare pour le lab sécurité. Je dis toujours que la meilleure des choses, c’est la gestion du temps. Il faut surtout savoir bien gérer son temps. Quand j’étais à Lagos, je me levais tous les matins à 4h du matin parce qu’à 5h on doit quitter la maison pour arriver au travail à 8h ou à 9h, surtout à cause des embouteillages. J’ai alors téléchargé toutes mes vidéos de cours de sécurité sur mon ordinateur et même sur mon téléphone. Je profitais alors du temps passé dans les embouteillages pour étudier. Cela me faisait donc 3h le matin à l’aller et 3h le soir au retour que je consacrais à mes cours. J’ai dû m’organiser comme cela pendant 2 à 3 mois. Il faut donc pouvoir se donner le temps. C’est vrai qu’il va falloir limiter pas mal de chose comme les sorties et quelques distractions avec les amis. J’ai aussi remarqué que les gens cherchent toujours la motivation, je pense qu’il faut se motiver soit même en s’entourant des gens qui partagent les mêmes visions et qui peuvent donc vous aider à atteindre vos objectifs.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges&nbsp;</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">: Je voudrais bien savoir comment la plupart des hommes que vous rencontrez dans votre carrière vous regardent, je veux dire étant femme, vous avez relevé pleins de défis d’homme.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Il n’y a pas beaucoup de femmes dans le domaine c’est vrai, mais j’en ai rencontré pas mal à Lagos. Il y avait des gens qui m’appelaient Mr Braun jusqu’à ce qu’ils me rencontrent et sont surpris que je sois une femme. J’ai toujours été en compétition avec les garçons depuis mon enfance, j’avais un grand frère avec qui je compétais toujours. Bref, j’ai toujours aimé depuis mon enfance faire des choses dites d’homme.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Est-ce que vous avez un dernier mot à l’attention des gens comme moi qui rêvent du CCIE, histoire de nous donner un coup de pouce.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Hilda</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: Tout le peut arriver à être CCIE Cisco ou encore d’autres certifications Microsoft, SAP ou autre, l’essentiel est de travailler pour et de ne surtout pas se décourager. Je sais bien que tu peux le faire et tu peux le faire mieux que moi, je te lance donc ce challenge. Je vous souhaite aussi beaucoup de courage.</span></p><p class=\"ql-align-justify\"><strong style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">Serges</strong><span style=\"color: rgb(31, 31, 31); background-color: rgb(255, 255, 255);\">&nbsp;: merci beaucoup Hilda pour les encouragements et surtout pour la disponibilité dont vous avez fait preuve pour qu’on puisse concrétiser cet entretien. La synchronisation de nos emplois du temps pour le faire n’était toujours pas évidente mais vous étiez toujours disponible pour un nouveau rendez-vous. Merci et tout le plaisir a été pour nous de vous avoir reçu.</span></p>','news_1.jpg','Panawe',1,9,'2017-01-04 09:19:52','2017-01-05 09:45:05',1),(2,'Le plus jeune Africain certifié CCNA ','2017-01-04','<p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Uriel Tiinga</strong><span style=\"background-color: transparent;\">&nbsp;CCNA Numéro CSCO13087371 passe en classe de 1ère C au Collège Protestant d’Agbalepedogan, à Lomé au TOGO</span></p><p>&nbsp;La certification CCNA (Cisco Certified Network Associate) valide la capacité à installer, opérer et dépanner un réseau informatique sécurisé de petite à moyenne taille.</p><p>Il a passé son examen CCNA en anglais. Dans les Ecoles d’Ingénieurs, même aux USA, la formation qui prépare à l’examen CCNA est dispensée entre la 3eme et la 4eme année d’Université. Cependant, au centre de formation de IPNET EXPERTS SA, à Lomé au Togo, non seulement diplômés (BTS, Licence Master, etc.) et professionnels de l’informatique, mais aussi collégiens et lycéens dès l’âge de 13 ans, viennent suivre la formation CCNA, entre autres.</p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Uriel Tiinga</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;,CCNA numéro CSCO13087371, a obtenu son sésame le 15 Octobre 2016 avec un score de 910 points sur 1 000. Il fera, à la rentrée 2016-2017, la classe de 1ère C au Collège Protestant d’Agbalépédogan à Lomé au Togo. Depuis l’âge de 12 ans, il suit régulièrement des cours informatiques : Microsoft Windows 8 (MCSA exam 70-687 et MCSA exam 70-688), Programmation Java, Construction de sites Web, Déploiement d’un réseau VoIP avec Elastix. Son objectif, avec le CCNA en poche, faire un stage en entreprise les vacances prochaines et préparer d’autres certifications (CCNA Security, MCSA Windows Server 2012), si possible avant son entrée à l’Université, ou il compte étudier le Génie Informatique.</span></p><p>Il a suivi toutes ces formations, y compris le CCNA, à IPNET EXPERTS SA, intégrateur de solutions et centre de formations CISCO, Microsoft, RedHat Enterprise Linux, VMware, Oracle et NetApp.</p><p>Le record mondial du plus jeune certifié CCNA s’appelle Vishalini, une indienne âgée de 11 ans au moment où elle a eu son CCNA, elle a ensuite obtenu son CCIE (written) à l’âge de 13 ans et demie.</p><p>Depuis l’année 2013,&nbsp;<strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">IPNET EXPERTS SA&nbsp;</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">a conçu un programme de formations informatiques pour Collégiens et Lycéens dont nous avons demandé l’adoption, ne serait-ce que partielle, dans l’enseignement, au moins par les établissements qui disposent déjà d’une salle informatique. Plus de 2 500 brochures dudit programme ont été gratuitement distribuées, notamment aux Proviseurs de tous les Collèges et Lycées de Lomé (Privés ou publics, laïcs ou confessionnels), à une partie des établissements scolaires des villes de Sokodé et Kara.</span></p><p>Ces mêmes formations sont offertes à IPNET EXPERTS SA toutes les vacances. Ce succès du jeune Uriel Tiinga montre que les premiers résultats positifs de ce programme de formation commencent à tomber.</p><p>Bien entendu, certaines des autorités des Ministère de tutelle d’alors ont reçu leurs copies de la brochure et des places gratuites pour inscrire leurs enfants lors des sessions de formation des vacances 2013.</p><p>Télécharger les documents du programme de formation informatique pour Collégiens et Lycéens :</p><p><a href=\"http://www.ipnetexperts.com/images/Fichierss_PDF/BROCHURE%20-%20INFORMATIQUES%20POUR%20%20COLLEGIENS%20VER2.0.pdf\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">Brochure</a></p><p><a href=\"http://www.ipnetexperts.com/images/Fichierss_PDF/POSTER%20%20-%20INFORMATIQUE%20POUR%20COLLEGIENS.pdf\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">Poster</a></p>','news_2.jpg','Panawe',1,8,'2017-01-04 09:23:58','2017-01-05 09:48:54',1),(3,'Interview du DG de iPNet Experts S.A ','2017-01-04','<p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">De nombreuses opportunités d’emplois offertes par internet ne sont pas saisies par les jeunes en général et ceux du Togo en particulier. Le manque d’informations de la part de ces jeunes pourrait être le principal handicap à l’origine de cette situation.</span></p><p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">Convaincu de l’impact d’internet sur le développement du continent africain à l’avenir, la société IPNet experts S.A spécialisée dans la formation en informatique a initié à l’endroit d’un groupe de jeunes togolais, une formation sur le thème ‘’comment le développement d’internet va impacter l’humanité ?’’.</span></p><p><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">Se basant sur des exemples concrets et chiffrés, M.Pawou BATANA le directeur général de cette structure organisatrice de la rencontre, a montré l’importance d’internet dans la révolution mondiale.</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Pourquoi avoir initié une formation sur l’impact d’internet sur l’humanité ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Nous sommes surpris de savoir que dans notre pays , les jeunes ne sont pas informés. Le plus souvent, ils se plaignent du chômage. Nous nous pensons qu’à l’avenir, il y aura beaucoup d’opportunités d’emplois pour les jeunes. Si les gens développent les compétences dans les domaines où il y a une forte demande, ils trouveront du travail.</span></p><p>Nous avons montré comment la révolution internet va impacter l’humanité en nous servant de 3 exemples dont 2 aux USA et un autre au Ghana.</p><p>Aux USA sur la période 2010 à 2020, il va avoir 51 000 diplômés niveau BAC+4 en informatique pour une offre d’emploi de 122 000 par an ; donc par an sur cette période, il y aura 2,4 fois plus d’emplois que de demandeurs d’emplois. Et à l’horizon 2020, il y aura aux USA 400 000 étudiants dans les universités en informatique. Dans le même temps, il y aura 1 million 400 mille emplois, ce qui constitue un gap de 1 million de mains d’œuvre à rechercher.</p><p>Ici au Togo faute de chiffres, on ne peut pas prévoir avec exactitude le nombre d ‘emplois qui seront créés. Au Ghana, le gouvernement a investi près de 5 mille milliards de FCFA pour construire un quartier high tech où il y aura de l’emploi pour 25 mille habitants, et des tours dont une qui comporte 75 étages. Ces tours vont abriter l’ensemble des acteurs des technologies et de l’information, donc de grandes firmes informatiques du monde qui vont créer 50 000 emplois. Ce sera le plus important centre du genre en Afrique. C’est dire que c’est un peu la Sillicon Valley bis.Et donc, la révolution informatique ou la révolution internet en Afrique sera conduite depuis le Ghana en Gold City.</p><p>Ces exemples montrent comment la grande révolution dans laquelle nous sommes entrés depuis les années 2010 a profondément impacté l’humanité, créant beaucoup d’emplois pour la jeunesse.</p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Est-ce qu’au Togo des atouts existent pour amener les jeunes à saisir des opportunités d’emplois via internet ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Il y a déjà des actions qui sont déjà engagées. Le gouvernement a investi par exemple une quinzaine de milliard de FCFA pour bâtir les infrastructures du réseau internet. Il s’agira de tirer les fibres optiques , de mettre au point des échangeurs informatiques pour permettre le raccordement d’un ministère à l’autre ; lorsque cette première phase du travail sera achevée, on assistera probablement au lancement des divers projets e-administration ; c’est dire que il peut s’agir d’une banque de données sur les infrastructures scolaires, d’une banque de données sur l’état civil central, sur les permis de conduire et sur les véhicules dans le pays. Et chaque projet est lui-même créateur d’emplois et permet une meilleure gouvernance ; ce qui va accélérer le développement de notre pays.</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">Horizon news</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: Comment à IPNet vous pensez faire de manière à amener les jeunes à capter les opportunités d’emplois en vue grâce à Internet, pour leur permettre de sortir du chômage ?</span></p><p><strong style=\"background-color: transparent; color: rgb(82, 82, 83);\">M. BATANA</strong><span style=\"background-color: transparent; color: rgb(82, 82, 83);\">&nbsp;: C’est pour ça que « IPNET experts » compte initier à partir de 2014 une série de formations destinées aux jeunes. Nous avons plusieurs programmes. Le premier est destiné aux jeunes diplômés en informatique, ou dans un domaine connexe pour des gens qui ont effectué d’autres études mais qui voudraient évoluer dans une carrière informatique.</span></p><p>C’est un programme de 15 mois à raison de 30% de cours théoriques et 70% de travaux pratiques, pour pouvoir former des gens opérationnels et utiles pour les entreprises. Ils pourront travailler au Togo, en Afrique, en Europe ou en Amérique. Le 2ème programme, c’est le programme informatique pour les managers ; il s’agira de prendre des gens spécialisés en gestion, contrôle de gestion, marketing, systèmes d’information pour leur assurer une formation dans les domaines comme les logiciels de gestion financière et comptable, de gestion de projets, de stocks, d’achats, de facturation, etc. Il sera également question d’apprendre des logiciels de gestion électronique et même des logiciels de gestion de communication.</p><p>Ce que nous attendons, c’est que les gens que ce soit en autodidacte, ou en venant suivre des formations chez nous, commencent à développer des compétences qui seront les plus recherchées demain sur le marché.</p><p>Source : |&nbsp;<a href=\"http://www.icilome.com/nouvelles/news.asp?id=11&amp;idnews=765838\" target=\"_blank\" style=\"background-color: transparent; color: rgb(82, 82, 83);\">icilome</a></p>','news_3.jpg','icilome.com',1,3,'2017-01-04 09:26:58','2017-01-05 03:09:57',1),(4,'Livre - Informatique : les métiers porteurs ','2017-01-04','<p class=\"ql-align-justify\">Pawou P. BATANA, Directeur Général du Groupe IPNET, Diplômé de DePaul University, School of Computing à Chicago aux USA, vient de publier un livre clef que toute personne, désireuse d’entreprendre des études informatiques à l’Université ou une formation professionnelle en informatique dans un centre spécialisé, devrait absolument lire. Le titre du livre est «&nbsp;INFORMATIQUE&nbsp;: LES METIERS PORTEURS&nbsp;»</p><p class=\"ql-align-justify\">Quelles sont les familles de métiers en informatique et les domaines de spécialisations les plus porteurs sur le marché du travail, à court et moyen termes&nbsp;? Quels sont les axes autours desquels les différents acteurs peuvent travailler en vue d’utiliser l’informatique comme outil de lutte contre le chômage&nbsp;? Quelle est la situation en termes de demande d’expertise en informatique dans les régions du globe qui pourraient aussi constituer des destinations de choix aux jeunes Africains (USA, Europe, Konza Technology City au Kenya, Hope City au Ghana, etc.). Pourquoi les certifications professionnelles sont si importantes en informatique&nbsp;? Lycéens, parents d’élèves, demandeurs d’emplois en informatique ou non, et mêmes certains professionnels pourraient trouver dans ce livre des réponses aux questions qu’ils se posent.</p><p class=\"ql-align-justify\"><br></p><p class=\"ql-align-justify\"><br></p><h1 class=\"ql-align-justify\"><a href=\"http://www.ipnetexperts.com/informatique.pdf\" target=\"_blank\"><strong>Télécharger le livre</strong></a></h1>','news_4.jpg','Pawou P. BATANA',1,10,'2017-01-05 02:17:46','2017-01-05 09:44:10',1);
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
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ONLINE_REGISTRATION`
--

LOCK TABLES `ONLINE_REGISTRATION` WRITE;
/*!40000 ALTER TABLE `ONLINE_REGISTRATION` DISABLE KEYS */;
INSERT INTO `ONLINE_REGISTRATION` VALUES (1,5,NULL,NULL,NULL,NULL,NULL,0,'2017-01-08 10:02:02','2017-01-08 10:02:02',1);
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
  `TUITION_ID` bigint(20) NOT NULL,
  `ENROLLMENT_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`PAYMENT_ID`),
  KEY `ENROLLMENT_ID` (`ENROLLMENT_ID`),
  KEY `TUITION_ID` (`TUITION_ID`),
  CONSTRAINT `FK_PAYMENT_2` FOREIGN KEY (`ENROLLMENT_ID`) REFERENCES `SENROLLMENT` (`ENROLLMENT_ID`),
  CONSTRAINT `FK_PAYMENT_3` FOREIGN KEY (`TUITION_ID`) REFERENCES `TUITION` (`TUITION_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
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
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `POSITION`
--

LOCK TABLES `POSITION` WRITE;
/*!40000 ALTER TABLE `POSITION` DISABLE KEYS */;
INSERT INTO `POSITION` VALUES (3,'Directeur Général','2017-01-08 09:12:03','2017-01-08 16:57:11',1,1),(4,'Chef du Département Sécurité Informatique','2017-01-08 10:10:43','2017-01-08 16:54:51',1,4),(5,'Directeur Général Adjoint','2017-01-08 16:53:42','2017-01-08 16:57:25',1,2),(6,'Directeur des Etudes','2017-01-08 16:54:11','2017-01-08 16:54:11',1,3),(7,'Chef du Departement Réseaux','2017-01-08 16:55:52','2017-01-08 16:56:04',1,5),(8,'Chef du Departement Systèmes','2017-01-08 16:56:36','2017-01-08 16:56:44',1,6),(9,'Adjoint au Chef du Département Réseaux','2017-01-08 16:59:10','2017-01-08 16:59:10',1,7),(10,'Formateur Réseaux','2017-01-08 16:59:49','2017-01-08 16:59:49',1,8),(11,'Formateur COMPTIA  et Microsoft','2017-01-08 17:00:27','2017-01-08 17:00:27',1,9);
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
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SESSION_HISTORY`
--

LOCK TABLES `SESSION_HISTORY` WRITE;
/*!40000 ALTER TABLE `SESSION_HISTORY` DISABLE KEYS */;
INSERT INTO `SESSION_HISTORY` VALUES (1,'35DF3FE2D1B2FCF0ACC3B7150386E5F2',1,'2017-01-04 09:00:35','2017-01-04 09:36:36','2017-01-04 09:00:35','2017-01-04 09:36:36',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(2,'AFDFAE9D56C920D844F00B81D1818B88',1,'2017-01-04 09:12:35','2017-01-04 10:24:37','2017-01-04 09:12:35','2017-01-04 10:24:37',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(3,'773BF507745249C94B6D35EAF2989F2A',1,'2017-01-04 09:31:54','2017-01-04 10:28:37','2017-01-04 09:31:54','2017-01-04 10:28:37',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64; rv:50.0) Gecko/20100101 Firefox/50.0','127.12.220.129',NULL),(4,'B9FE06DF0C6EBBDCA836660324A56F9D',1,'2017-01-04 09:56:20','2017-01-04 10:31:37','2017-01-04 09:56:20','2017-01-04 10:31:37',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(5,'5D514A4654F497D3E97DD34AF41D4A05',1,'2017-01-04 10:06:02','2017-01-04 10:48:37','2017-01-04 10:06:02','2017-01-04 10:48:37',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(6,'99E04081A2B8C6E78BF5060AD86072B5',1,'2017-01-04 15:43:34','2017-01-04 16:23:38','2017-01-04 15:43:34','2017-01-04 16:23:39',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(7,'E839681592C8EE04EFF204E561E85E0E',1,'2017-01-04 21:31:22','2017-01-04 22:16:40','2017-01-04 21:31:22','2017-01-04 22:16:40',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(8,'4C377FBE5635DA714247549B2077E604',1,'2017-01-05 00:03:14','2017-01-05 01:27:41','2017-01-05 00:03:14','2017-01-05 01:27:41',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(9,'3CBBB8A6AA2FFD5BC849A0D86E7A7684',1,'2017-01-05 00:38:04','2017-01-05 02:18:42','2017-01-05 00:38:04','2017-01-05 02:18:42',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(10,'36D3D85BAFAB60828A702A88BC068393',1,'2017-01-05 00:50:28','2017-01-05 01:50:41','2017-01-05 00:50:28','2017-01-05 01:50:41',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(11,'E366172F9BC032FC4DE0FF735F73F8A5',1,'2017-01-05 01:37:21','2017-01-05 02:56:43','2017-01-05 01:37:21','2017-01-05 02:56:43',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(12,'509E15174364DE4D9B86C6CBA9A46338',1,'2017-01-05 02:31:56','2017-01-05 03:52:43','2017-01-05 02:31:56','2017-01-05 03:52:43',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(13,'A5938EB1C2C1A976370F906AAF7A4475',1,'2017-01-05 03:09:16','2017-01-05 04:24:43','2017-01-05 03:09:16','2017-01-05 04:24:43',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(14,'E7E1CC2ED869ADB44F758F724C7A6AB0',1,'2017-01-05 04:02:16','2017-01-05 04:35:43','2017-01-05 04:02:16','2017-01-05 04:35:43',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(15,'15EEA6934B5F45EC2AC8D97DA629A8E7',1,'2017-01-05 09:42:51','2017-01-05 10:42:57','2017-01-05 09:42:51','2017-01-05 10:42:57',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(16,'27B3ED89BCA73553D9A57A8A75A5BBAA',1,'2017-01-05 14:50:09','2017-01-05 15:36:58','2017-01-05 14:50:09','2017-01-05 15:36:58',1,'199.47.37.3','199.47.37.3','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(17,'C87E2FA6582D69E66910B06F3BA6CBEE',1,'2017-01-06 03:52:41','2017-01-06 04:27:02','2017-01-06 03:52:41','2017-01-06 04:27:02',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(18,'2E4B82BE691F3B3DA3D096F9E1FEBC39',1,'2017-01-06 03:59:27','2017-01-06 04:46:02','2017-01-06 03:59:27','2017-01-06 04:46:02',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(19,'3D1106E8A151F939EEAE3D3BC5B11453',1,'2017-01-07 05:29:27','2017-01-07 06:41:10','2017-01-07 05:29:27','2017-01-07 06:41:10',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(20,'69ED5ADC82D6EDA740D054DBA86E1F5A',1,'2017-01-07 08:22:46','2017-01-07 08:57:11','2017-01-07 08:22:46','2017-01-07 08:57:11',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(21,'FF4ADFA9CE0E3C47255EB7F963B21338',1,'2017-01-07 08:29:48','2017-01-07 09:03:11','2017-01-07 08:29:48','2017-01-07 09:03:11',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(22,'680819BE543D972DBA42C01CEBD438B7',1,'2017-01-07 09:03:39','2017-01-07 09:38:11','2017-01-07 09:03:39','2017-01-07 09:38:11',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(23,'C872C76DC058BE6EF0F85B5CA7F9279F',1,'2017-01-07 09:15:23','2017-01-07 09:46:11','2017-01-07 09:15:23','2017-01-07 09:46:11',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(24,'B4D3151B6CAC27E5374CC121F0BDCE53',3,'2017-01-07 09:27:11','2017-01-07 09:57:11','2017-01-07 09:27:11','2017-01-07 09:57:11',3,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(25,'975C3F33A9FC3F374705F383A02F47DF',3,'2017-01-07 09:29:27','2017-01-07 10:00:12','2017-01-07 09:29:27','2017-01-07 10:00:12',3,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(26,'6FD6232B82469A999F77FC79C805F5D3',4,'2017-01-07 09:29:52','2017-01-07 10:00:11','2017-01-07 09:29:52','2017-01-07 10:00:12',4,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(27,'3EE46E18ACA559B1135D213508D3306D',4,'2017-01-07 09:30:43','2017-01-07 10:01:12','2017-01-07 09:30:43','2017-01-07 10:01:12',4,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(28,'1C2666AE1BC126DD72D9550DF0EFBCDC',1,'2017-01-07 13:31:23','2017-01-07 14:12:14','2017-01-07 13:31:23','2017-01-07 14:12:14',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(29,'73D665F1676A5DB1258AB625A8F1C18E',1,'2017-01-07 14:02:17','2017-01-07 14:59:14','2017-01-07 14:02:17','2017-01-07 14:59:14',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(30,'C7CAF4F8BE86927087A75CEC029FA381',1,'2017-01-07 19:36:27','2017-01-07 20:12:16','2017-01-07 19:36:27','2017-01-07 20:12:16',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(31,'046B1996001F9BB29B02D39FF8DA97D2',1,'2017-01-07 20:26:00','2017-01-07 21:18:23','2017-01-07 20:26:00','2017-01-07 21:18:23',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(32,'60FA8A8B9F48279D86F24F5E9A56B10C',1,'2017-01-08 08:57:23','2017-01-08 10:23:28','2017-01-08 08:57:23','2017-01-08 10:23:28',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(33,'BFC152834872CCBF439B7C7159BF4B31',1,'2017-01-08 09:28:30','2017-01-08 10:02:28','2017-01-08 09:28:30','2017-01-08 10:02:28',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(34,'A3BC657E3813B5E535FB5F481FFC5522',1,'2017-01-08 09:53:54','2017-01-08 10:45:29','2017-01-08 09:53:54','2017-01-08 10:45:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(35,'FB8F654D6E2C7A32F002248A89178071',1,'2017-01-08 10:16:40','2017-01-08 10:52:29','2017-01-08 10:16:40','2017-01-08 10:52:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(36,'DA83774FAA374D8E60C6320B510C39AA',1,'2017-01-08 10:40:36','2017-01-08 11:18:29','2017-01-08 10:40:36','2017-01-08 11:18:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(37,'AFF8257748926D9069FBB8F68F42E748',1,'2017-01-08 11:01:01','2017-01-08 11:41:29','2017-01-08 11:01:01','2017-01-08 11:41:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(38,'668420F5506506CF4E88B7C3868F432D',1,'2017-01-08 11:12:13','2017-01-08 11:42:29','2017-01-08 11:12:13','2017-01-08 11:42:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(39,'FE2D99CD1E21A2DAD5FC5E0C37B121A7',1,'2017-01-08 11:14:33','2017-01-08 11:56:29','2017-01-08 11:14:33','2017-01-08 11:56:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(40,'940688A0093FED1B5F03C828E89E4F96',1,'2017-01-08 11:17:46','2017-01-08 11:59:29','2017-01-08 11:17:46','2017-01-08 11:59:29',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(41,'53030ED6A1CE442D886B6CEFBE538B26',1,'2017-01-08 11:27:44','2017-01-08 12:20:29','2017-01-08 11:27:44','2017-01-08 12:20:29',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64; rv:50.0) Gecko/20100101 Firefox/50.0','127.12.220.129',NULL),(42,'C13F4094AB984B44A90CE1008F9FEA9D',1,'2017-01-08 11:29:16','2017-01-08 17:10:31','2017-01-08 11:29:16','2017-01-08 17:10:31',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(43,'FD4E734650940185341A6098BA81FD03',1,'2017-01-08 16:32:22','2017-01-08 17:04:31','2017-01-08 16:32:22','2017-01-08 17:04:31',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(44,'8DA69CAEC2703291EA9793815FBF5711',1,'2017-01-08 16:41:46','2017-01-08 17:24:31','2017-01-08 16:41:46','2017-01-08 17:24:31',1,'73.211.51.57','73.211.51.57','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/51.0.2704.79 Safari/537.36 Edge/14.14393','127.12.220.129',NULL),(45,'AF6C68B23FB3B64BA642E999089ECDD5',1,'2017-01-08 18:35:07','2017-01-08 20:04:32','2017-01-08 18:35:07','2017-01-08 20:04:32',1,'41.207.171.16','41.207.171.16','Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL),(46,'D138F2A13C4AEAC67D25150C2060F93B',1,'2017-01-08 20:40:37','2017-01-08 21:12:33','2017-01-08 20:40:37','2017-01-08 21:12:33',1,'75.60.1.211','75.60.1.211','Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.87 Safari/537.36','127.12.220.129',NULL);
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
  PRIMARY KEY (`SUBJECT_ID`),
  UNIQUE KEY `UNIQUE_SUBJECT` (`CODE`)
) ENGINE=InnoDB AUTO_INCREMENT=84 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `SUBJECT`
--

LOCK TABLES `SUBJECT` WRITE;
/*!40000 ALTER TABLE `SUBJECT` DISABLE KEYS */;
INSERT INTO `SUBJECT` VALUES (1,'Mathématiques Discretes II','<p>DISCRETE MATHEMATICS II</p>',NULL,'2017-01-08 04:06:25','2017-01-08 10:18:27',1,'MAT 141'),(2,'Algorithmes de Chiffrement','<p>CODES AND CIPHERS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:23:09',1,'CSC 233'),(3,'Introduction aux Bases de Données','<p>INTRODUCTION TO DATABASES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:28:02',1,'IT 240'),(4,'Réseaux Appliqués et Sécurité - CCNA Security','<p>APPLIED NETWORKS AND SECURITY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:51:30',1,'IT 263'),(5,'Mathématiques Discrètes I','<p>DISCRETE MATHEMATICS I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:32:56',1,'MAT 140'),(6,'Introduction à l’Informatique I','<p>INTRODUCTION TO COMPUTER SCIENCE I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:39:40',1,'CSC 241'),(7,'Programmation en Python','<p>PYTHON FOR PROGRAMMERS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:41:12',1,'CSC 243'),(8,'Aglais Technique et Générale','<p>ANGLAIS TECHNIQUE ET GÉNÉRALE</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:52:02',1,'ATG 001'),(9,'Techniques de Communication','<p>TECHNIQUE DE COMMUNICATION</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:02:43',1,'TDC 002'),(10,'Structure des Données en Java I','<p>DATA STRUCTURES IN JAVA I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:13:46',1,'CSC 300'),(11,'Structure des Données en Java II','<p>DATA STRUCTURES IN JAVA II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:14:19',1,'CSC 301'),(12,'Système Informatique I','<p>COMPUTER SYSTEMS I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:32:56',1,'CSC 373'),(13,'Système Informatique II','<p>COMPUTER SYSTEMS II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:33:21',1,'CSC 374'),(14,'Fondements de Assurance de l’Information','<p>FUNDAMENTALS OF INFORMATION ASSURANCE</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:35:31',1,'CNS 340'),(15,'Introduction aux Réseaux Locaux','<p>INTRODUCTION TO LOCAL AREA NETWORKS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:36:28',1,'TDC 363'),(16,'Technologies d’Interconnexion des Réseaux','<p>NETWORK INTERCONNECTION TECHNOLOGIES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:37:43',1,'TDC 365'),(17,'Développement Personnel','<p>DEVELOPPEMENT PERSONNEL</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:38:26',1,'DP 003'),(18,'Méthodologies de Recherche d\'Emploi','<p>MÉTHODOLOGIE DE RECHERCHE D’EMPLOI</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:39:36',1,'DP 004'),(19,'Les Bases de la Sécurité des Réseaux','<p>FUNDAMENTALS OF NETWORK SECURITY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:42:05',1,'TDC 377'),(20,'Practicum Télécommunication et la Sécurité des Réseaux','<p>TELECOMMUNICATION AND NETWORK SECURITY PRACTICUM</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:46:19',1,'TDC 379'),(21,'Réponse Forensique et d\'Incident d\'Ordinateur','<p>COMPUTER FORENSIC AND INCIDENT RESPONSE</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:49:23',1,'CNS 320'),(22,'Sécurité à l’Hôte','<p>HOST BASED SECURITY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:50:52',1,'CNS 378'),(23,'Méthodologies de Recherche d\'Emploi','<p>METHODOLOGIE DE RECHERCHE D’EMPLOI</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:54:13',1,'MDR 005'),(24,'Conduite et Evaluation des Projets','<p>CONDUITE ET EVALUATION DE PROJETS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:55:06',1,'CEP 006'),(25,'Introduction à la Comptabilité I','<p>INTRODUCTION TO ACCOUNTING I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 11:56:00',1,'ACC 101'),(26,' FINANCE FOR NON-BUSINESS MAJORS',' FINANCE FOR NON-BUSINESS MAJORS','subject.jpg','2017-01-08 04:06:25','2017-01-07 17:39:22',1,'FIN 290'),(27,'Questions Juridiques, Ethiques et Sociales dans la Sécurité de l\'Information','<p>LEGAL, ETHICAL AND SOCIAL ISSUES IN INFORMATION SECURITY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:01:15',1,'CNS 228'),(28,'Communication Professionnelle et Commerciale','<p>BUSINESS AND PROFESSIONAL COMMUNICATION</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:02:24',1,'ORGC 201'),(29,'Ingenierie de la Sécurité des Systèmes d\'Information I','<p>INFORMATION SYSTEMS SECURITY ENGINEERING I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:03:51',1,'CNS 394'),(30,'Ingenierie de la Sécurité des Systèmes d\'Information II','<p>INFORMATION SYSTEMS SECURITY ENGINEERING II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:04:20',1,'CNS 395'),(31,'Introduction à la Technologie du Web','<p>INTRODUCTORY COMPUTING FOR THE WEB</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:07:51',1,'IT 130'),(32,'Développement Web I','<p>WEB DEVELOPMENT I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:08:40',1,'IT 231'),(33,'Introduction à la Programmation Appliquée','<p>INTRODUCTION TO APPLIED PROGRAMMING</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:10:32',1,'IT 211'),(34,'Développement Web II','<p>WEB DEVELOPMENT II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:11:49',1,'IT 232'),(35,'Application Programmation Orienté Objet','<p>APPLIED OO PROGRAMMING</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:15:12',1,'IT 212'),(36,'Développement d\'Applications Avancées','<p>ADVANCED APPLICATION DEVELOPMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:16:33',1,'IT 313'),(37,'Techniques d\'Analyse et de Conception','<p>ANALYSIS AND DESIGN TECHNIQUES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:17:48',1,'IS 215'),(38,'Introduction à l\'Interaction Humain-Ordinateur','<p>INTRODUCTION TO HUMAN-COMPUTER INTERACTION</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:19:03',1,'ISM 210'),(39,'Projets de Technologie Communautaires','<p>COMMUNITY-BASED TECHNOLOGY PROJECTS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:20:00',1,'IT 278'),(40,'Analyse des Données','<p>DATA ANALYSIS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:21:29',1,'IT 223'),(44,'Concepts des Sytèmes','<p>SYSTEM CONCEPTS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:24:54',1,'IT 373'),(45,'Système de Gestion de Contenu','<p>CONTENT MANAGEMENT SYSTEMS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:25:43',1,'IT 320'),(47,'Gestion de Projets Logiciels','<p>SOFTWARE PROJECT MANAGEMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:33:20',1,'IS 372'),(48,'Développement d\'Interface Utilisateur pour Systèmes Interactifs','<p>USER INTERFACE DEVELOPMENT FOR INTERACTIVE SYSTEMS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:34:26',1,'IT 330'),(49,'Projets Logiciels pour Clients Communautaires I','<p>SOFTWARE PROJECTS FOR COMMUNITY CLIENTS I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:35:49',1,'IT 394'),(50,'Projet Logiciel pour Client Communautaire II','<p>SOFTWARE PROJECTS FOR COMMUNITY CLIENTS II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:57:32',1,'IT 395'),(52,'Projets Logiciels pour Clients Communautaires II','<p>INTRODUCTION TO COMPUTER SCIENCE II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 12:59:43',1,'CSC 242'),(53,'Conception et Analyse des Algorithmes','<p>DESIGN AND ANALYSIS OF ALGORITHMS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:01:57',1,'CSC 321'),(54,'Concept des Languages de Programmation','<p>CONCEPTS OF PROGRAMMING LANGUAGES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:03:19',1,'CSC 347'),(55,'Optimisé C++','<p>OPTIMIZED C++</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:08:24',1,'CSC 361'),(57,'Redaction Technique','<p>TECHNICAL WRITING</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:17:51',1,'WRD 204'),(58,'Développement des Graphiques Informatique II','<p>COMPUTER GRAPHICS DEVELOPMENT II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 13:23:56',1,'GPH 329'),(59,'Géométrie 3D Appliquée','<p>APPLIED 3D GEOMETRY</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:15:38',1,'GAM 325'),(60,'Développement de Jeux Orienté Objets','<p>OBJECT-ORIENTED GAME DEVELOPMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:14:50',1,'GAM 372'),(61,'Programmation du Moteur de Jeu I','<p>GAME ENGINE PROGRAMMING I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:13:50',1,'GAM 374'),(62,'Programmation du Moteur de Jeu II','<p>GAME ENGINE PROGRAMMING II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:12:59',1,'GAM 377'),(63,'Développement des Jeux Multijoueurs','<p>MULTIPLAYER GAME DEVELOPMENT</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:11:56',1,'GAM 390'),(64,'Projet de Développement des Jeux I','<p>GAME DEVELOPMENT PROJECT I</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:11:01',1,'GAM 394'),(65,'Projet de Développement des Jeux II','<p>GAME DEVELOPMENT PROJECT II</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:10:33',1,'GAM 395'),(66,'L\'Ordinateur et le Système de Télécommunication','<p>COMPUTERS IN TELECOMMUNICATIONS SYSTEMS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:09:17',1,'TDC 311'),(67,'Principe de Communication des Données','<p>PRINCIPLES OF DATA COMMUNICATIONS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:07:53',1,'TDC 362'),(69,'Technologies de Communication Par Voix','<p>VOICE COMMUNICATIONS TECHNOLOGIES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:07:03',1,'TDC 364'),(71,'Communication en Petit Groupe','<p>SMALL GROUP COMMUNICATION</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:05:46',1,'ORGC 212 '),(72,'Art Oratoire','<p>PUBLIC SPEAKING</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:03:46',1,'CMN 104'),(73,'Services d\'Accès Numériques','<p>DIGITAL ACCESS SERVICES</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:03:05',1,'TDC 372'),(74,'Protocoles des Réseaux','<p>NETWORK PROTOCOLS</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:02:13',1,'TDC 375'),(75,'Projet de Réseaux (Capstone)','<p>Projet de Réseaux (Capstone)</p>','subject.jpg','2017-01-08 04:06:25','2017-01-08 10:00:32',1,'TDC 376'),(76,'Certified Ethical Hacker (CEH)',NULL,'subject.jpg','2017-01-08 13:53:55','2017-01-08 13:53:55',1,'CEH'),(77,'Windows Server 2012',NULL,'subject.jpg','2017-01-08 13:54:49','2017-01-08 13:54:49',1,'MCSA'),(78,'Cisco CCNA Routing & Routing',NULL,'subject.jpg','2017-01-08 13:58:41','2017-01-08 13:58:41',1,'CCNA R&S'),(79,'Orcle Certified  Associate',NULL,'subject.jpg','2017-01-08 13:59:38','2017-01-08 13:59:38',1,'OCA'),(80,'Oracle Certified Associate Java Programmer',NULL,'subject.jpg','2017-01-08 14:01:36','2017-01-08 14:01:36',1,'OCAJp'),(81,'Mongodb Certified Developer Associate',NULL,'subject.jpg','2017-01-08 14:02:37','2017-01-08 14:02:37',1,'MCDA'),(82,'Certified Master Mobile Application Developer',NULL,'subject.jpg','2017-01-08 14:03:29','2017-01-08 14:03:29',1,'MMAD'),(83,'RedHat Certified System Administrator',NULL,'subject.jpg','2017-01-08 14:06:35','2017-01-08 14:06:35',1,'RHCSA');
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
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TEACHER`
--

LOCK TABLES `TEACHER` WRITE;
/*!40000 ALTER TABLE `TEACHER` DISABLE KEYS */;
INSERT INTO `TEACHER` VALUES (1,'123456789',2,1,NULL,'2017-01-04','<ul><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">24 ans d’expérience professionnelle</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">M.Sc. Réseaux, Sécurité &amp; Systèmes Informatiques, DePaul University School of Computing, Chicago USA, Novembre 2001</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">Cisco Certified Security Professional (CCSP)</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">Cisco Certified Network Professional (CCNP)</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">Ingénieur en Systèmes de Télécommunications, ENSPT, Abidjan RCI, Mars 1991</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">DUESII en Physiques, Juin 1988, UL, Lomé, TOGO</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">BAC II Série D 1986, Collège Chaminade, Kara, TOGO</span></li></ul><p><br></p>',NULL,'2017-01-04 09:48:12','2017-01-08 09:57:33',1,3),(2,'1234567',5,1,NULL,'2017-01-08','<ul><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">5 ans d’expérience professionnelle</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">CCNP : Cisco Certified Network Professional, Routing &amp; Swithcing</span></li><li><span style=\"background-color: rgb(255, 255, 255); color: rgb(82, 82, 83);\">MCSE Messaging : Microsoft Certified Solution Expert, Messaging</span></li></ul>',NULL,'2017-01-08 10:07:10','2017-01-08 10:11:02',1,4);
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
  `DESCRIPTION` varchar(100) NOT NULL,
  `DUE_DATE` date DEFAULT NULL,
  `AMOUNT` decimal(10,0) NOT NULL,
  `CREATE_DATE` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `MOD_DATE` timestamp NOT NULL DEFAULT '0000-00-00 00:00:00',
  `MOD_BY` bigint(20) NOT NULL,
  `SCHOOLYEAR_ID` mediumint(9) NOT NULL,
  `TUITION_TYPE_ID` mediumint(9) NOT NULL,
  PRIMARY KEY (`TUITION_ID`),
  KEY `SCHOOLYEAR_ID` (`SCHOOLYEAR_ID`),
  KEY `TUITION_TYPE_ID` (`TUITION_TYPE_ID`),
  CONSTRAINT `FK_TUITION_1` FOREIGN KEY (`SCHOOLYEAR_ID`) REFERENCES `SCHOOLYEAR` (`SCHOOLYEAR_ID`),
  CONSTRAINT `FK_TUITION_3` FOREIGN KEY (`TUITION_TYPE_ID`) REFERENCES `TUITION_TYPE` (`TUITION_TYPE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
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
  `PASSWORD` varchar(50) NOT NULL,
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
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `USERS`
--

LOCK TABLES `USERS` WRITE;
/*!40000 ALTER TABLE `USERS` DISABLE KEYS */;
INSERT INTO `USERS` VALUES (1,'TCHACODE2017@#','Esso',' - Admin',NULL,'user_1.jpg',1,'admin@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-08 09:46:07','2017-01-04 06:52:21','M',1,NULL,NULL,'Lome',215,64,NULL,1),(2,'123','Pawou Piniwe','Batana',NULL,'user_2.jpg',2,'teacher@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-08 09:46:55','2017-01-04 06:52:21','M',1,'2672078728','13838 the lakes blvd','Lome',215,64,'78660',1),(3,'123','Meheza','Batana',NULL,'user.jpg',3,'student@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-04 09:46:48','2017-01-04 06:52:21','M',1,'+228 2222222','Tour iPNET','Lome',215,215,'05 BP 507',1),(4,'123','Kossi',' - Parent',NULL,'user.jpg',4,'parent@ipnetuniversity.com',NULL,'2017-01-04 06:52:21','2017-01-04 06:52:21','2017-01-04 06:52:21','M',1,NULL,NULL,'Lome',215,64,NULL,1),(5,'123','Meheza','Batana',NULL,'user_5.jpg',2,'meheza.batana@ipnetexperts.com',NULL,'2017-01-08 10:02:02','2017-01-08 10:09:35','1982-12-31 05:00:00','M',1,'228 22 51 77 77','TOUR IPNET, Agbalepedo, Lossossime','Lome',215,215,'05 BP 507',0);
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

-- Dump completed on 2017-01-08 16:25:06
