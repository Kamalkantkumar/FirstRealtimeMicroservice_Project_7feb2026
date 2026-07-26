@echo off
echo ==================================
echo 1.Building: discovery-server_Eureka
echo ==================================
cd ../discovery-server_Eureka
call mvn clean package -DskipTests

echo *************************************************************************************************************
echo ==================================
echo 2.Building: spring-cloud-config
echo ==================================
cd ../spring-cloud-config
call mvn clean package -DskipTests

echo ************************************************************************************************************
echo ==================================
echo 3.Building: api-gateway
echo ==================================
cd ../api-gateway
call mvn clean package -DskipTests

echo ***********************************************************************************************************
echo ==================================
echo 4.Building: auth-service
echo ==================================
cd ../auth-service
call mvn clean package -DskipTests

echo ***********************************************************************************************************
echo ==================================
echo 5.Building: customer-service
echo ==================================
cd ../customer-service
call mvn clean package -DskipTests

echo ***********************************************************************************************************
echo ==================================
echo 6.Building: loan-service
echo ==================================
cd ../loan-service
call mvn clean package -DskipTests

# Return back to the script directory when finished
cd ../build-package-of-AllServices
echo All builds completed successfully!
pause