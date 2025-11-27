package com.coursereg.coursereg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


//sudo pkill -f mysqld
//sudo /usr/local/mysql/support-files/mysql.server stop 2>/dev/null
//
//sudo /usr/local/mysql/support-files/mysql.server start
//
//mysql -u root -p

@SpringBootApplication
public class CourseregApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseregApplication.class, args);
	}

}
