# Day 04 - Generics — 타입 안정성

# 학습 목표
1. 제네릭이 필요한 이유 이해하기
2. 제네릭 클래스 만들기
3. 제네릭 메서드 만들기
4. 제네릭을 컬렉션에 적용하기

# 제네릭(Generic)이란?
클래스나 메서드를 만들 때 사용할 데이터 타입을 미리 정하지 않고, 사용하는 시점에 지정하는 기능

GenericBasic.java
- ArrayList<String>
- 타입 안정성
- 제네릭 타입 지정

GenericBox.java
 - class Box<T>
 - 제네릭 필드와 생성자
 - getValue(), setValue()
 - Java 메서드 선언 순서: 접근제어자 반환타입 메서드이름(매개변수)

GenericMethod.java
 - <T> 메서드 선언
 - 여러 타입의 매개변수 처리
 - 제네릭 메서드 호출

 GenericPair.java
 - 서로 다른 두 타입을 하나의 제네릭 클래스에서 관리