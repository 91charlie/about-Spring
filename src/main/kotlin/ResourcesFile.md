
# resources
	소스코드를 제외한, HTML, CSS, JS, 환경파일들을 저장하는 폴더
## static
	 CSS, 자바스크립트, 이미지등 저장하고 필수적이진 않다. 
## templates
	템플릿 파일 저장. 서버사이드 렌더링의 핵심이 된다. 필수적이진 않다.
	*서버사이드 렌더링 - 서버측에서 렌더링된 이미지를 제공*
	*클라이언트사이드 렌더링 - 서버 측에서는 링크만 제공하면 이미지 렌더링은 사용자가 한다.*
## application.properties
	프로젝트의 환경 변수와 DB의 설정등이 저장되어있다. 필수이다.
	위 예시처럼 확장자명을 .yml or .yaml 으로 대체 가능하다. 이는 계층 구조를 가지고있다.
	 .properties 확장자명의 우선순위가 높기 때문에 다른 확장자명 사용시 
	 .properties 파일을 삭제하고 사용한다.

### application.yml
	`server:`
	  `port: 8080`
	
	`---`
	`spring:`
	  `config:`
	    `activate:`
	      `on-profile: dev`
	`server:`
	  `port: 8081`
	  
	yml 파일의 계층 구조는 중복된 코드를 줄이고 구조를 한눈에 파악할 수 있게 해준다.

-----------------------------------------------
### application.properties
	`datasource.url=jdbc:mysql://localhost:3306/test`
	`datasource.username=root`
	`datasource.password=1234`
	`datasource.pool.max-size=30`

	.properties의 경우 내용이 많아질 수록 중복된 코드가 늘어나고 구조를 파악하기 힘들어진다.
