# Spring Framework
	Java 기반 애플리캐이션 개발을 지원하는 오픈소스 프레임워크.
	Java의 대표적인 백엔드 개발 프레임워크이다.

## 1. IOC
	스프링 컨테이너는 자바 객체를 담고 직접 관리한다.
	스프링 컨테이너가 담고 있는 자바 객체는 Bean 이다.
#### 스프링 컨테이너는 IOC 기반이다.
	IOC?
		Inversion Of Control == 제어 역전
		기존의 프로그램은 객체 생성, 의존성 객체 생성 및 주입, 메소드 호출 등의 과정을 
		사용자가 직접 제어하는 구조였다. 하지만 스프링은
		객체 생성부터 생명주기 등 모든 제어권을 스프링 컨테이너에 위임하게 된다. 
		이때 사용자와 스프링 컨테이너간 제어역전이 발생하는 것이다.
		
	IOC는 "DL","DI" 으로 구현된다.
		DL (Dependency Lookup)
			개발자가 컨테이너 내에서 제공하는 API를 직접 호출하여 사용하고자 하는 
			빈을 조회하는 방법. (의존 관계 검색)
		DI (Dependency Injection)
			의존성 주입이다. 객체지향 프로그래밍에서 하나의 객체가 다른 객체를 사용하는 것을 
			의미한다. 스프링 컨테이너는 각 빈의 의존 관계 정보를 바탕으로 서로 연결해준다.
			
	Bean Component를 스프링 컨테이너에 포함시켜야한다.
		1. @configuration + @Bean 어노테이션 조합
			예)
			`@Configuration
			  public class AppConfig {
				   @Bean 
				   public IHelloService helloService() {
				    return new HelloService(); }`
		2. ComponentScan 계열 어노테이션 사용
			@Component, @Controller, @Service, @Repository 등이 있다.
			위 어노테이션은 모두 @Component를 포함한다.
## 2. POJO
	Plain Old Java Object == 순수한 오래된 자바 객체
		1. 자바 외의 다른 기술이나 규약에 얽매이지않는다.
		2. 특정 환경(프레임워크)에 종속되지 않는다.
	스프링은 이러한 특징으로 재사용성, 확장성을 확보했다.
	객체지향적은 설계를 제한 없이 적용할 수 있다.
	
	스프링 이전 EJB(Enterprise Java Bean) 기술을 이용한 각 기업의
	개발 프레임워크는 특정 기술에 종속적이었기 때문이다.
	따라서 보다 범용적인 언어를 사용하는 스프링 프레임워크는 
	특정 프레임 워크의 구조에 대한 소요를 줄이고 비즈니스 로직에 더 집중할 수 있다.
# Spring Boot
	스프링 부트 스타터 라는 프로젝트 명으로 시작했다.
	간단한 설정과 구성으로 빠르게 어플리캐이션 개발을 할 수 있다.

## 기존 스프링과의 차이점
	1. 간결한 설정 
		기본적인 설정을 자동으로 처리하므로 설정이 간결하다
	2. 내장 서버
		별도의 외부서버 없이도 애플리캐이션 실행가능. 
		톰캣WAS(Web Application Server) 내장
	3. 의존성 관리 최소화
	4. 운영 편의성
## 어노테이션
	@SpringBootApplication
		초기에 볼 수 있는 메인함수와 같은 어노테이션.
		@SpringBootConfiguration 
			->@Configuration의 확장된 형태
		@EnableAutoConfiguration 
			-> configuration 어노테이션에 포함되는 클래스는 자동으로 bean으로 등록된다.
		@ComponentScan 
			-> component 어노테이션을 스캔하여 bean을 스프링컨테이너에 포함시킨다.

