# Diplom_2
Проект по автоматизации API тестирования сервиса Stellar Burgers

В проекте реализованы проверки:
* создания пользователя
* регистрации уже существующего пользователя
* регистрации пользователя без обязательных полей
* авторизации пользователя
* авторизации с неверными данными
* создания заказа с авторизацией
* создания заказа без авторизации
* создания заказа с ингредиентами
* создания заказа без ингредиентов
* создания заказа с неверным хешем ингредиентов

## Структура проекта

```
Diplom_2/
├── pom.xml
├── README.md
├── .gitignore
├── src/
│   ├── main/
│   │   └── java/
│   │     
│   └── test/
│       └── java/
│           └── constants
│           │    ├── Urls
│           └── data
│           │    ├── TestData
│           └── models
│           │    ├── OrderCreate
│           │    ├── UserCreate
│           │    ├── UserLogin
│           └── order
│           │    ├── OrderCreateTest 
│           └── steps
│           │    ├── OrderSteps
│           │    ├── UserSteps
│           └── user
│           │    ├── UserCreateTest
│           │    ├── UserLoginTest
│           └── utils    
│                ├── BaseTest
```
## Технологии
* Java 11
* Maven
* JUnit 4
* RestAssured
* Allure

## Настройка среды
Клонировать репозиторий:
```bash
git clone https://github.com/tea1311/Diplom_2.git
```
Импортировать проект в IntelliJ IDEA. Убедиться, что установлен JDK 11 
Maven подтянет зависимости автоматически при открытии проекта.

## Запуск тестов
```bash
  mvn clean test
```
## Отчет Allure

* Генерация отчета
``` bash 
  mvn allure:report
```
* Открыть отчет 
``` bash 
  mvn allure:serve
```
Отчет откроется в браузере