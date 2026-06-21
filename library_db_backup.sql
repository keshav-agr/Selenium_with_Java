-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: library_db
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `book_det1`
--

DROP TABLE IF EXISTS `book_det1`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `book_det1` (
  `book_no` varchar(5) NOT NULL,
  `title` varchar(50) DEFAULT NULL,
  `sub_code` varchar(5) DEFAULT NULL,
  `author` varchar(50) DEFAULT NULL,
  `publisher` varchar(50) DEFAULT NULL,
  `status` varchar(1) DEFAULT NULL,
  `yop` varchar(4) DEFAULT NULL,
  `price` int DEFAULT NULL,
  PRIMARY KEY (`book_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book_det1`
--

LOCK TABLES `book_det1` WRITE;
/*!40000 ALTER TABLE `book_det1` DISABLE KEYS */;
INSERT INTO `book_det1` VALUES ('BI001','Clones','Bio','Ian','XYZ','S','1997',700),('BI002','DNA','Bio','Watson','XYZ','S','unkn',575),('CH001','Elements','Che','Robert','XYZ','S','1890',250),('CH002','Nucleus','Che','Hilburn','XYZ','S','1992',350),('MA001','Calculus','Mat','Newton','PQR','S','UNKN',195),('MA002','Algebra','Mat','Raman','PQR','S','1990',190),('MA003','Vectors','Mat','Richard','PQR','S','unkn',200),('PH001','Chaos','Phy','Feynman','ABC','S','1997',300),('PH002','Relativity','Phy','Einestein','ABC','S','1902',400),('PH003','Relativity','Phy','Einestein','ABCD','O','1902',400);
/*!40000 ALTER TABLE `book_det1` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cust_new`
--

DROP TABLE IF EXISTS `cust_new`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cust_new` (
  `CUSTOMER_ID` int NOT NULL,
  `CUST_LAST_NAME` varchar(20) NOT NULL,
  `DATE_OF_BIRTH` datetime DEFAULT NULL,
  `ACCOUNT_MGR_ID` int DEFAULT NULL,
  PRIMARY KEY (`CUSTOMER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cust_new`
--

LOCK TABLES `cust_new` WRITE;
/*!40000 ALTER TABLE `cust_new` DISABLE KEYS */;
INSERT INTO `cust_new` VALUES (145,'Pacino','1946-02-19 00:00:00',145),(147,'Roberts','1944-03-21 00:00:00',145),(148,'Steenburgen','1950-04-10 00:00:00',145),(149,'Rampling','1941-04-20 00:00:00',145),(174,'Seignier','1944-03-21 00:00:00',149),(282,'Danson','1988-06-07 00:00:00',145),(308,'Dunaway','1957-07-08 00:00:00',148),(326,'Olin','1959-09-06 00:00:00',147),(360,'Capshaw','1977-08-01 00:00:00',148),(378,'Sen','1953-09-30 00:00:00',149),(452,'Coyote','1949-01-31 00:00:00',147);
/*!40000 ALTER TABLE `cust_new` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_new`
--

DROP TABLE IF EXISTS `order_new`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_new` (
  `ORDER_ID` int NOT NULL,
  `ORDER_DATE` datetime NOT NULL,
  `ORDER_MODE` varchar(8) DEFAULT NULL,
  `CUSTOMER_ID` int NOT NULL,
  `ORDER_TOTAL` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`ORDER_ID`),
  KEY `CUSTOMER_ID` (`CUSTOMER_ID`),
  CONSTRAINT `order_new_ibfk_1` FOREIGN KEY (`CUSTOMER_ID`) REFERENCES `cust_new` (`CUSTOMER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_new`
--

LOCK TABLES `order_new` WRITE;
/*!40000 ALTER TABLE `order_new` DISABLE KEYS */;
INSERT INTO `order_new` VALUES (2364,'2007-08-29 00:00:00','online',145,37319.40),(2366,'2007-08-29 00:00:00','online',145,60065.00),(2367,'2008-06-28 00:00:00','online',148,2854.20),(2368,'2008-07-27 00:00:00','online',149,10474.60),(2383,'2008-05-12 00:00:00','online',145,144054.80),(2385,'2007-12-08 00:00:00','online',147,36374.70),(2386,'2007-12-06 00:00:00','online',148,1500.80),(2406,'2007-06-29 00:00:00','direct',148,21116.90),(2425,'2007-11-17 00:00:00','direct',147,295892.00),(2427,'2007-11-10 00:00:00','direct',149,14087.50),(2434,'2007-09-13 00:00:00','direct',149,268651.80),(2451,'2007-12-18 00:00:00','direct',148,9055.00),(2455,'2007-09-20 00:00:00','direct',145,9500.00);
/*!40000 ALTER TABLE `order_new` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stu_detl`
--

DROP TABLE IF EXISTS `stu_detl`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stu_detl` (
  `stu_code` varchar(5) NOT NULL,
  `name` varchar(50) DEFAULT NULL,
  `dept_code` varchar(50) DEFAULT NULL,
  `fine` int DEFAULT NULL,
  PRIMARY KEY (`stu_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stu_detl`
--

LOCK TABLES `stu_detl` WRITE;
/*!40000 ALTER TABLE `stu_detl` DISABLE KEYS */;
INSERT INTO `stu_detl` VALUES ('S001','Rupal','Mat',NULL),('S002','Minu','Mat',NULL),('S003','Preet','Phy',NULL),('S004','Abeet','Comm',NULL),('S005','Neha','Che',NULL),('S006','Reshma','Comp',NULL),('S007','Arun','Comp',NULL),('S008','Ayesha','Comm',NULL),('S009','Rahul','Che',NULL),('S010','Karan','Phy',NULL),('S011','John','Phy',NULL);
/*!40000 ALTER TABLE `stu_detl` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-20  0:36:18
