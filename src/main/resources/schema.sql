CREATE TABLE IF NOT EXISTS `flyer` (
  `flyer_id` int AUTO_INCREMENT  PRIMARY KEY,
  `name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `mobile_number` varchar(20) NOT NULL,
  `created_at` date NOT NULL,
  `created_by` varchar(20) NOT NULL,
  `updated_at` date DEFAULT NULL,
  `updated_by` varchar(20) DEFAULT NULL
);

CREATE TABLE IF NOT EXISTS `trip` (
  `flyer_id` int NOT NULL,
  `trip_id` int AUTO_INCREMENT PRIMARY KEY,
  `from_city` varchar(100) NOT NULL,
  `to_city` varchar(100) NOT NULL,
  `trip_date_time` date NOT NULL,
  `created_at` date NOT NULL,
  `created_by` varchar(20) NOT NULL,
  `updated_at` date DEFAULT NULL,
  `updated_by` varchar(20) DEFAULT NULL
);

CREATE TABLE IF NOT EXISTS `locations` (
  `location_id` int NOT NULL PRIMARY KEY,
  `city` varchar(100) NOT NULL
);