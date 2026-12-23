# Day 5 — 객체 정렬 (Comparable & Comparator)

# 정렬(Sorting): 데이터를 특정한 기준에 따라 순서대로 배치하는 것


SortBasic.java	
- 기본 정렬	
- Arrays.sort(): 배열을 오름차순으로 정렬
- Collections.sort(): 리스트를 오름차순으로 정렬

ComparablePractice.java	
- Comparable: 객체끼리 어떤 기준으로 정렬할지 클래스 내부에 정의하는 인터페이스
- compareTo() 메서드
  반환값의 부호에 따라 정렬 순서를 결정

ComparatorPractice.java	
- Comparator: 별도 객체에 정렬 기준 정의, 다양한 정렬 기준
- compare() 메서드

SortCodingTest.java
- 정렬 코딩 테스트