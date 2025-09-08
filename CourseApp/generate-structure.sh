#!/bin/bash

# Base package path
BASE_DIR="com/shivam/courseapp"

# Create directories
mkdir -p $BASE_DIR/{entity,repository,service,controller,dto}

# Create Java files for entities
touch $BASE_DIR/entity/User.java
touch $BASE_DIR/entity/Course.java
touch $BASE_DIR/entity/Enrollment.java
touch $BASE_DIR/entity/Review.java

# Create Java files for repositories
touch $BASE_DIR/repository/UserRepository.java
touch $BASE_DIR/repository/CourseRepository.java
touch $BASE_DIR/repository/EnrollmentRepository.java
touch $BASE_DIR/repository/ReviewRepository.java

# Create Java files for services
touch $BASE_DIR/service/UserService.java
touch $BASE_DIR/service/CourseService.java
touch $BASE_DIR/service/EnrollmentService.java
touch $BASE_DIR/service/ReviewService.java

# Create Java files for controllers
touch $BASE_DIR/controller/CourseController.java
touch $BASE_DIR/controller/ReviewController.java
touch $BASE_DIR/controller/EnrollmentController.java

# Create DTOs
touch $BASE_DIR/dto/CourseDto.java
touch $BASE_DIR/dto/ReviewDto.java
touch $BASE_DIR/dto/EnrollmentDto.java

echo "Project structure and class files created successfully."
