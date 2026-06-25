# deliciousBusan QA 로그

> deliciousBusan 프로젝트 학습 중 발생한 Q&A 기록.


## Q18. @JsonIgnore와 @ToString.Exclude 이해하기 (과제)

**상태: 📌 미해결 — 직접 실험해보기**

### 개념
양방향 관계(@OneToMany + @ManyToOne)를 걸면 객체가 서로를 가리켜 무한 참조가 생긴다.
이 무한 참조가 터지는 순간이 두 곳:

| 어노테이션 | 터지는 순간 | 역할 |
|---|---|---|
| @JsonIgnore | API 응답 시 JSON 변환할 때 | 이 필드는 JSON에 포함하지 마 |
| @ToString.Exclude | log.info() 등 로그 출력 시 | 이 필드는 toString()에 빼 |

### 직접 확인해보는 방법
1. @JsonIgnore 없이 양방향 엔티티를 API로 응답해보기 → 어떤 에러가 나는지 확인
2. @ToString.Exclude 없이 log.info(entity) 해보기 → 어떻게 터지는지 확인

**이해 완료 후 여기에 결과 메모할 것**

---

## Q19. deliciousBusan — 양방향 관계 실습 세션 (2026-06-25)

### 배운 것

**1. 시니어의 작업 시작 순서**
- ERD 읽기 → entity 폴더 파일 이름 확인 → 그때 코드 작성
- 코드 먼저 열지 않는다. "읽기 → 이해 → 작성" 순서

**2. ERD 읽는 법**
- 테이블 목록 센다
- 선(연결선) 방향 본다 — 선이 붙은 쪽에 FK가 있다
- 컬럼 목록에서 FK 확인 (열쇠 아이콘)
- FK 있는 쪽 = 자식 = @ManyToOne

**3. mappedBy에 뭘 쓰는가**
- DB 컬럼 이름(shop_id) ❌
- **Java 필드 이름(shop)** ✅
- 반대편 엔티티를 열어서 내가 직접 쓴 변수 이름을 확인한다

**4. findBy 뒤에 뭘 쓰는가**
- DB 컬럼 이름(shop_name) ❌
- **Java 필드 이름(shopName)** ✅

**5. 반환 타입 — 하나 vs 여러 개**
```java
TagTb findByTagName(String name);              // 하나만
List<ShopTb> findByShopNameContaining(String name);  // 여러 개
```

**6. @JsonIgnore, @ToString.Exclude** → Q18 참고 (과제로 남김)

---

### 실수 기록

| 실수 | 올바른 것 | 이유 |
|---|---|---|
| `User user` | `UserTb user` | 이 프로젝트 클래스 이름은 UserTb — 파일 먼저 확인 |
| `mappedBy = "shop_id"` | `mappedBy = "shop"` | DB 컬럼 아니라 Java 필드 이름 |
| `List<ShopTagTb> shops` | `List<ShopTagTb> shopTags` | 변수 이름은 내용물을 반영해야 함 |
| `<TagTb> findByTagName` | `TagTb findByTagName` | 꺾쇠 없이 클래스 이름만 쓴다 |

---

### 오늘 완성한 것
- FavoriteTb: @ManyToOne user, shop ✅
- ShopTagTb: @ManyToOne shop, tag ✅
- UserTb: @OneToMany favorites ✅
- ShopTb: @OneToMany shopTags, favorites ✅
- TagTb: @OneToMany shopTags ✅
- FavoriteTbRepository: findByUser, findByShop ✅
- ShopTagTbRepository: findByShop, findByTag ✅
- ShopTbRepository: findByShopNameContaining, findByAddressContaining ✅
- TagTbRepository: findByTagName ✅
- UserTbRepository: 미완료 (오늘 여기서 종료)

### 남은 과제
- UserTbRepository: findByUserName 작성
- 5개 질문 테스트 코드 작성 및 실행
