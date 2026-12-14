pipeline {
    agent any
    stages {
         stage('Checkout') {
            step{
               Checkout scm
            }
         }
         stage('Build') {
             step{
                echo 'Compiling java application'
                bat 'javac App.java AppTest.java'
             }
         }
         stage('Test') {
             step{
                echo 'Executing automated tests'
                bat 'java -cp . AppTest'
             }
         }
         stage('Run Application') {
             step{
                echo 'Running java application'
                bat 'java -cp . App'
             }
         }
    }
    posts {
        sucess {
            echo 'CI pipeline running sucesfully'
        }
        failure {
            echo 'CI pipeline fialed'
        }
    }
}
