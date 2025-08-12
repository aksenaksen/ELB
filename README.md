# ELB - E-Commerce Application

헥사고날 아키텍처를 적용한 Spring Boot 기반 E-Commerce 애플리케이션

## 🏗️ 아키텍처

```
com.example.elb/
├── product/                      # Product 도메인
│   ├── domain/                   # JPA Entity (Product.java)
│   ├── application/
│   │   ├── port/in/             # 인바운드 포트 (UseCase)
│   │   ├── port/out/            # 아웃바운드 포트 (RepositoryPort)
│   │   └── service/             # 비즈니스 서비스
│   ├── infrastructure/
│   │   └── persistence/         # JPA Repository + Adapter
│   └── adapter/web/             # REST Controller
│
└── user/                        # User 도메인 (동일한 구조)
```

## 🚀 실행 방법

### 1. Docker Compose로 실행 (권장)

```bash
# 전체 스택 실행 (MySQL + Application)
docker-compose up -d

# 로그 확인
docker-compose logs -f elb-app

# 종료
docker-compose down
```

### 2. 로컬 개발 환경

```bash
# MySQL만 실행
docker-compose up -d mysql

# 애플리케이션 실행
./gradlew bootRun
```

## 📊 API 엔드포인트

### Product API
- `POST /api/products` - 상품 생성
- `GET /api/products?page=0&size=10` - 상품 목록 (페이징)
- `GET /api/products/{id}` - 상품 조회
- `PUT /api/products/{id}` - 상품 수정
- `DELETE /api/products/{id}` - 상품 삭제

### User API
- `POST /api/users` - 사용자 생성
- `GET /api/users?page=0&size=10` - 사용자 목록 (페이징)  
- `GET /api/users/{id}` - 사용자 조회
- `PUT /api/users/{id}` - 사용자 수정
- `DELETE /api/users/{id}` - 사용자 삭제

### Health Check
- `GET /actuator/health` - 애플리케이션 상태 확인

## 🛠️ 기술 스택

- **Framework**: Spring Boot 3.5.4
- **Language**: Java 24
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Architecture**: Hexagonal Architecture (Ports & Adapters)
- **Validation**: Bean Validation
- **Monitoring**: Spring Boot Actuator
- **Containerization**: Docker & Docker Compose

## 📝 주요 특징

- ✅ 헥사고날 아키텍처 적용
- ✅ 포트-어댑터 패턴으로 의존성 역전
- ✅ 도메인 중심 설계
- ✅ JPA Entity를 도메인으로 직접 사용
- ✅ Java Records 활용 (Command, Response)
- ✅ 완전한 테스트 가능성
- ✅ Docker 컨테이너화 지원

## 🔧 환경 변수

| 변수명 | 기본값 | 설명 |
|--------|--------|------|
| `SPRING_DATASOURCE_URL` | `jdbc:mysql://localhost:3306/coupang` | MySQL 연결 URL |
| `SPRING_DATASOURCE_USERNAME` | `root` | MySQL 사용자명 |
| `SPRING_DATASOURCE_PASSWORD` | `123` | MySQL 비밀번호 |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `update` | JPA DDL 전략 |