/*
Annotations count

Category	Count	Unique (not in main)	Also in main
Spring Boot	26	13	13
Spring Framework	60	38	22
JUnit 5	47	46	1
Mockito	4	4	0
Lombok	16	16	0
Jakarta	5	1	4
Jackson	6	6	0
Java	11	2	9
Custom (in this file)	4	4	0
Total	179	130	49
 */

package com.example.springboot_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Native;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.IndicativeSentencesGeneration;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledForJreRange;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.DisabledIfSystemProperty;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.junit.jupiter.api.condition.DisabledOnJre;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledForJreRange;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.api.parallel.Isolated;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.FieldSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.autoconfigure.condition.ConditionalOnJava;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnResource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnThreading;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.boot.thread.Threading;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.DeprecatedConfigurationProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.boot.context.properties.bind.Name;
import org.springframework.boot.system.JavaVersion;
import org.springframework.boot.test.autoconfigure.OverrideAutoConfiguration;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJson;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.context.PropertyMapping;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureWebMvc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Role;
import org.springframework.context.annotation.Scope;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.test.annotation.Commit;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.annotation.Timed;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.NestedTestConfiguration;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.TestContext;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.jdbc.SqlMergeMode;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.support.AbstractTestExecutionListener;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.test.context.transaction.BeforeTransaction;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.annotation.Generated;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Priority;
import jakarta.annotation.Resource;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Cleanup;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Singular;
import lombok.SneakyThrows;
import lombok.Synchronized;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

/**
 * Deliberately annotation-heavy test class (demo / practice). Many annotations
 * here are unrelated to what the tests actually do. They are only here to show
 * what is available and that they can coexist without errors.
 *
 * Annotations are grouped by origin with banner comments:
 *   SPRING BOOT      -> org.springframework.boot.*
 *   SPRING FRAMEWORK -> org.springframework.* (core, context, test, web, tx ...)
 *   JUNIT / MOCKITO  -> org.junit.* / org.mockito.*
 *   LOMBOK           -> lombok.*
 *   JAKARTA / JACKSON-> jakarta.* / com.fasterxml.*
 *   PLAIN JAVA       -> java.lang.* / java.lang.annotation.*
 */

// =====================================================================
// SPRING BOOT annotations (org.springframework.boot.*)
// =====================================================================
@SpringBootTest(
		classes = SpringbootDemoApplication.class,
		webEnvironment = SpringBootTest.WebEnvironment.MOCK,
		properties = {"demo.annotation.test=true"})
@AutoConfigureMockMvc
@AutoConfigureWebMvc
@AutoConfigureJson
@AutoConfigureJsonTesters
@OverrideAutoConfiguration(enabled = true)
@SpringbootDemoApplicationTests.DemoMapped(flag = true)
@ExtendWith(OutputCaptureExtension.class)

// =====================================================================
// SPRING FRAMEWORK annotations (org.springframework.* but not Boot)
// =====================================================================
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
@TestPropertySource(properties = {"demo.greeting=hello from tests", "spring.main.banner-mode=off"})
@TestExecutionListeners(
		listeners = SpringbootDemoApplicationTests.DemoListener.class,
		mergeMode = TestExecutionListeners.MergeMode.MERGE_WITH_DEFAULTS)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ANNOTATED)
@NestedTestConfiguration(NestedTestConfiguration.EnclosingConfiguration.INHERIT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
@Import({SpringbootDemoApplicationTests.ExtraTestConfig.class,
		SpringbootDemoApplicationTests.DemoTestComponent.class})
@Transactional
@Rollback
@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)

// =====================================================================
// JUNIT 5 + MOCKITO annotations (org.junit.* / org.mockito.*)
// =====================================================================
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
@DisplayName("Annotation-heavy Spring Boot test")
@DisplayNameGeneration(DisplayNameGenerator.Standard.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Tags({@Tag("spring"), @Tag("demo")})
@Timeout(value = 120, unit = TimeUnit.SECONDS)
@Execution(ExecutionMode.SAME_THREAD)
@Isolated

// =====================================================================
// LOMBOK annotations (lombok.*)
// =====================================================================
@Slf4j

// =====================================================================
// JAKARTA annotations (jakarta.*)
// =====================================================================
@Priority(10)
@Generated("demo")

// =====================================================================
// PLAIN JAVA annotations (java.lang.*)
// =====================================================================
@SuppressWarnings({"unused", "deprecation", "rawtypes"})
@SpringbootDemoApplicationTests.DemoJava("first")
@SpringbootDemoApplicationTests.DemoJava("second")
class SpringbootDemoApplicationTests {

	// ------------------------------------------------------------------
	// Fields - SPRING BOOT
	// ------------------------------------------------------------------

	@Autowired
	private DemoProps demoProps;

	@Autowired
	private DemoRecordProps demoRecordProps;

	// ------------------------------------------------------------------
	// Fields - SPRING FRAMEWORK
	// ------------------------------------------------------------------

	@Autowired
	private ApplicationContext context;

	@Autowired
	private TaskRepository realRepositoryHolder;

	@Value("${demo.greeting:default greeting}")
	private String greeting;

	@Value("${missing.property:fallback}")
	private String fallback;

	@Value("#{T(java.lang.Math).max(1, 2)}")
	private int spelValue;

	@Autowired
	@Qualifier("demoMarker")
	private String marker;

	@Autowired
	@Lazy
	private DemoService demoService;

	@Autowired(required = false)
	private DemoService optionalService;

	@Autowired
	private ObjectProvider<DemoService> serviceProvider;

	@Autowired
	private List<DemoService> allServices;

	@MockitoSpyBean
	private TaskController spiedController;

	@MockitoBean
	private Greeter greeterBean;

	@DynamicPropertySource
	static void dynamicProperties(DynamicPropertyRegistry registry) {
		registry.add("demo.dynamic", () -> "dynamic-value");
	}

	// ------------------------------------------------------------------
	// Fields - JUNIT / MOCKITO
	// ------------------------------------------------------------------

	@AutoClose
	private final AutoCloseable closer = () -> log.info("@AutoClose closed");

	@TempDir
	static Path sharedTempDir;

	@RegisterExtension
	static DemoExtension demoExtension = new DemoExtension();

	@Mock
	private Greeter greeterMock;

	@Spy
	private ArrayList<String> spiedList = new ArrayList<>();

	@Captor
	private ArgumentCaptor<String> captor;

	List<String> fieldValues = List.of("f1", "f2");

	// ------------------------------------------------------------------
	// Fields - JAKARTA
	// ------------------------------------------------------------------

	@Resource(name = "demoMarker")
	private String resourceMarker;

	// ------------------------------------------------------------------
	// Fields - PLAIN JAVA
	// ------------------------------------------------------------------

	@Native
	static final int NATIVE_CONSTANT = 42;

	// ------------------------------------------------------------------
	// Lifecycle - JAKARTA
	// ------------------------------------------------------------------

	@PostConstruct
	void postConstruct() {
		log.info("@PostConstruct");
	}

	@PreDestroy
	void preDestroy() {
		log.info("@PreDestroy");
	}

	// ------------------------------------------------------------------
	// Lifecycle - JUNIT
	// ------------------------------------------------------------------

	@BeforeAll
	void beforeAll() {
		log.info("@BeforeAll");
	}

	@AfterAll
	void afterAll() {
		log.info("@AfterAll");
	}

	@BeforeEach
	void beforeEach(TestInfo info) {
		log.info("@BeforeEach {}", info.getDisplayName());
	}

	@AfterEach
	void afterEach() {
		log.info("@AfterEach");
	}

	// ------------------------------------------------------------------
	// Lifecycle - SPRING
	// ------------------------------------------------------------------

	@BeforeTransaction
	public void beforeTransaction() {
		log.info("@BeforeTransaction");
	}

	@AfterTransaction
	public void afterTransaction() {
		log.info("@AfterTransaction");
	}

	// ------------------------------------------------------------------
	// Tests
	// ------------------------------------------------------------------

	@Test
	@Order(1)
	@DisplayName("context loads")
	@Tag("smoke")
	@Timeout(60)
	void contextLoads() {
		assertNotNull(context);
	}

	@Test
	@Order(2)
	@Deprecated(since = "1.0", forRemoval = false)
	@Rollback(true)
	@Timed(millis = 60000)
	@EnabledIf("alwaysTrue")
	void interviews() {
		Threads();
	}

	@Test
	@Order(3)
	@Commit
	@EnabledOnOs({OS.WINDOWS, OS.LINUX, OS.MAC})
	@DisabledOnOs(OS.AIX)
	@EnabledOnJre({JRE.JAVA_17, JRE.JAVA_21, JRE.JAVA_24, JRE.JAVA_25})
	@EnabledForJreRange(min = JRE.JAVA_21)
	@EnabledIfSystemProperty(named = "java.version", matches = ".+")
	@DisabledIfSystemProperty(named = "never.set.property", matches = ".*")
	@EnabledIfEnvironmentVariable(named = "PATH", matches = ".+")
	@DisabledIfEnvironmentVariable(named = "NEVER_SET_ENV_VAR", matches = ".*")
	@DisabledInNativeImage
	void conditionalAnnotations() {
		assertTrue(true);
	}

	@RepeatedTest(2)
	@Order(5)
	void repeated() {
		assertTrue(greeting.length() > 0);
	}

	@ParameterizedTest
	@Order(6)
	@ValueSource(strings = {"alpha", "beta"})
	@NullAndEmptySource
	void parameterized(String value) {
		log.info("value = {}", value);
	}

	@Test
	@Order(7)
	void beansAndProperties() {
		assertNotNull(marker);
		assertEquals(marker, resourceMarker);
		assertNotNull(greeting);
		assertNotNull(spiedController);
		assertNotNull(greeterBean);
		assertEquals(2, spelValue);
		assertEquals("fallback", fallback);
		assertNotNull(demoService);
		assertNotNull(serviceProvider.getIfAvailable());
		assertTrue(allServices.size() >= 1);
		assertEquals("hello from tests", demoProps.getGreeting());
		assertEquals("rec", demoRecordProps.name());
		assertEquals(5, demoRecordProps.maxSize());
	}

	@ParameterizedTest
	@Order(8)
	@CsvSource({"a,1", "b,2"})
	void csvSource(String letter, int number) {
		assertTrue(number > 0);
	}

	@ParameterizedTest
	@Order(9)
	@MethodSource("names")
	void methodSource(String name) {
		assertNotNull(name);
	}

	Stream<String> names() {
		return Stream.of("one", "two");
	}

	@ParameterizedTest
	@Order(10)
	@EnumSource(value = TimeUnit.class, names = {"SECONDS", "MINUTES"})
	void enumSource(TimeUnit unit) {
		assertNotNull(unit);
	}

	@ParameterizedTest
	@Order(11)
	@NullSource
	@EmptySource
	void nullAndEmptySeparately(String value) {
		log.info("null-or-empty: '{}'", value);
	}

	@ParameterizedTest
	@Order(12)
	@ArgumentsSource(DemoArguments.class)
	void argumentsSource(String text, int length) {
		assertEquals(length, text.length());
	}

	@TestFactory
	@Order(13)
	Stream<DynamicTest> dynamicTests() {
		return Stream.of("x", "yy").map(s ->
				DynamicTest.dynamicTest("dynamic " + s, () -> assertTrue(s.length() > 0)));
	}

	@Test
	@Order(14)
	@Composed
	@ResourceLock("demo-resource")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, readOnly = false, timeout = 30)
	@Sql(statements = "select 1", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
	@Sql(statements = "select 2", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD,
			config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.INFERRED))
	void composedAndSql() {
		assertTrue(true);
	}

	@Test
	@Order(15)
	void tempDir(@TempDir Path dir) {
		assertTrue(dir.toFile().exists());
		assertTrue(sharedTempDir.toFile().exists());
	}

	@Test
	@Order(16)
	void capturedOutput(CapturedOutput output) {
		System.out.println("captured-marker");
		assertTrue(output.getOut().contains("captured-marker"));
	}

	@Test
	@Order(17)
	void lombokAnnotations() {
		Person p = Person.builder().name("Ann").age(30).tag("a").tag("b").build();
		p.setAge(31);
		assertEquals(31, p.getAge());
		assertEquals(2, p.getTags().size());
		assertEquals(new Person("Ann", 31, p.getTags()), p);
		assertEquals(5, Util.twice(2) + 1);
		Point pt = Point.builder().x(1).y(2).build();
		assertEquals(3, pt.getX() + pt.getY());
		assertEquals(4, pt.withX(2).getX() + pt.getY());
		sneaky();
		synced();
		nonNull("x");
		cleanup();
	}

	@ParameterizedTest
	@Order(18)
	@FieldSource("fieldValues")
	void fieldSource(String value) {
		assertTrue(value.startsWith("f"));
	}

	@Test
	@Order(19)
	void mockitoAnnotations() {
		greeterMock.greet("bob");
		spiedList.add("x");
		assertEquals(1, spiedList.size());
		assertNotNull(captor);
	}

	@Test
	@Order(20)
	void jacksonAnnotationsCompile() {
		Dto dto = new Dto();
		dto.id = 1;
		assertEquals(1, dto.id);
	}

	@Test
	@Order(21)
	void springMvcAnnotationsCompile() {
		assertNotNull(new DemoWebController().hello("x", "y", null));
	}

	@Test
	@Order(22)
	void asyncAndScheduledBeanWorks() {
		demoService.runAsync();
		assertEquals("DemoService", demoService.toString());
	}

	@SneakyThrows
	void sneaky() {
		Thread.sleep(1);
	}

	@Synchronized
	void synced() {
		log.info("synchronized");
	}

	void nonNull(@NonNull String s) {
		log.info("nonNull {}", s);
	}

	@SneakyThrows
	void cleanup() {
		@Cleanup
		java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
		out.write(1);
	}

	@Deprecated
	@SuppressWarnings("unused")
	void Threads() {
		System.out.println("Threads here!!");
	}

	boolean alwaysTrue() {
		return true;
	}

	@SafeVarargs
	private static <T> List<T> listOf(T... items) {
		return List.of(items);
	}

	// ==================================================================
	// Nested test classes and helper types
	// ==================================================================

	// ---------- JUNIT: nested test class ----------
	@Nested
	@Order(1)
	@DisplayName("nested group")
	@IndicativeSentencesGeneration(separator = " -> ", generator = DisplayNameGenerator.ReplaceUnderscores.class)
	@Tag("nested")
	@TestMethodOrder(MethodOrderer.MethodName.class)
	class NestedTests {

		@Test
		@DisplayName("nested test")
		void nested() {
			assertNotNull(context);
		}
	}

	// ---------- PLAIN JAVA: custom annotations ----------
	@Target({ElementType.TYPE, ElementType.METHOD})
	@Retention(RetentionPolicy.RUNTIME)
	@Documented
	@Inherited
	@Tag("composed")            // JUnit meta-annotation
	@DisplayName("composed annotation")
	@interface Composed {
	}

	@Target(ElementType.TYPE)
	@Retention(RetentionPolicy.RUNTIME)
	@Repeatable(DemoJavas.class)
	@interface DemoJava {
		String value();
	}

	@Target(ElementType.TYPE)
	@Retention(RetentionPolicy.RUNTIME)
	@interface DemoJavas {
		DemoJava[] value();
	}

	@Target(ElementType.TYPE)
	@Retention(RetentionPolicy.RUNTIME)
	@PropertyMapping("demo.mapped")   // SPRING BOOT meta-annotation
	@interface DemoMapped {
		boolean flag() default true;
	}

	@FunctionalInterface
	interface Greeter {
		String greet(String name);
	}

	// ---------- SPRING: beans with scheduling / async / events ----------
	static class DemoService {
		@Async
		public void runAsync() {
			// runs on the async executor
		}

		@Scheduled(initialDelay = 3_600_000, fixedDelay = 3_600_000)
		public void scheduledNeverFiresInTests() {
		}

		@EventListener(ContextRefreshedEvent.class)
		public void onRefresh() {
		}

		@Transactional(readOnly = true)
		public void readOnly() {
		}

		@Override
		public String toString() {
			return "DemoService";
		}
	}

	static class DemoExtension implements BeforeEachCallback {
		@Override
		public void beforeEach(ExtensionContext context) {
			// registered via @RegisterExtension
		}
	}

	static class DemoArguments implements ArgumentsProvider {
		@Override
		public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
			return Stream.of(Arguments.of("abc", 3), Arguments.of("hello", 5));
		}
	}

	static class DemoListener extends AbstractTestExecutionListener {
		@Override
		public void beforeTestClass(TestContext testContext) {
			// demo listener, does nothing
		}
	}

	// ---------- SPRING BOOT: configuration properties ----------
	@ConfigurationProperties(prefix = "demo")
	@lombok.Getter
	@lombok.Setter
	static class DemoProps {
		private String greeting;

		@NestedConfigurationProperty
		private Inner inner = new Inner();

		private String oldName;

		@DeprecatedConfigurationProperty(reason = "demo only", replacement = "demo.greeting")
		public String getOldName() {
			return oldName;
		}

		static class Inner {
			public String value;
		}
	}

	@ConfigurationProperties("demo.record")
	record DemoRecordProps(
			@DefaultValue("rec") String name,
			@Name("max-size") @DefaultValue("5") int maxSize) {
	}

	// ---------- SPRING BOOT: test component ----------
	@TestComponent
	static class DemoTestComponent {
	}

	// ---------- SPRING FRAMEWORK: stereotype + web annotations ----------
	// (nested classes of a test class are excluded from component scanning,
	//  so these are never registered - they only demonstrate the annotations)
	@Component
	static class DemoComponent {
	}

	@Service
	static class DemoServiceStereotype {
	}

	@Repository
	static class DemoRepositoryStereotype {
	}

	@Controller
	@SessionAttributes("demo")
	static class DemoPlainController {
		@ModelAttribute("x")
		String x() {
			return "x";
		}

		@InitBinder
		void binder() {
		}
	}

	@RestController
	@RequestMapping(path = "/demo-unused", method = RequestMethod.GET)
	@CrossOrigin(origins = "*")
	static class DemoWebController {

		@GetMapping("/hello/{id}")
		@ResponseBody
		String hello(@PathVariable("id") String id,
				@RequestParam(name = "q", required = false) String q,
				@RequestHeader(name = "X-Demo", required = false) String header) {
			return "hello " + id;
		}

		@PostMapping
		@ResponseStatus(HttpStatus.CREATED)
		String create(@RequestBody String body, @CookieValue(name = "c", required = false) String cookie) {
			return body;
		}

		@PutMapping("/{id}")
		String put(@PathVariable String id, @RequestBody String body) {
			return body;
		}

		@PatchMapping("/{id}")
		String patch(@PathVariable String id, @RequestBody String body) {
			return body;
		}

		@DeleteMapping("/{id}")
		void delete(@PathVariable String id) {
		}

		@ExceptionHandler(IllegalStateException.class)
		@ResponseStatus(HttpStatus.BAD_REQUEST)
		String onError(IllegalStateException e) {
			return e.getMessage();
		}
	}

	@RestControllerAdvice
	static class DemoAdvice {
		@ExceptionHandler(RuntimeException.class)
		@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
		String handle(RuntimeException e) {
			return e.getMessage();
		}
	}

	// ---------- JACKSON annotations ----------
	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonPropertyOrder({"id", "name"})
	static class Dto {
		@JsonProperty("id")
		int id;
		@JsonAlias({"title", "label"})
		String name;
		@JsonIgnore
		String secret;
	}

	// ---------- LOMBOK annotations ----------
	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	@Accessors(chain = false)
	@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
	static class Person {
		String name;
		int age;
		@Singular
		List<String> tags;
	}

	@lombok.Value
	@Builder
	@lombok.With
	static class Point {
		int x;
		int y;
	}

	@UtilityClass
	static class Util {
		int twice(int n) {
			return n * 2;
		}
	}

	// ---------- SPRING BOOT + SPRING: test configuration ----------
	@TestConfiguration(proxyBeanMethods = false)                         // Spring Boot
	@AutoConfigureOrder(0)                                               // Spring Boot
	@EnableConfigurationProperties({DemoProps.class, DemoRecordProps.class}) // Spring Boot
	@Profile("test")                                                     // Spring
	@Role(BeanDefinition.ROLE_APPLICATION)                               // Spring
	@PropertySource(value = "classpath:does-not-exist.properties", ignoreResourceNotFound = true) // Spring
	@EnableAsync                                                         // Spring
	@EnableScheduling                                                    // Spring
	static class ExtraTestConfig {

		@Bean
		@Lazy
		@Scope("singleton")
		@Description("A marker bean used only to demonstrate bean annotations")
		String demoMarker() {
			return "marker";
		}

		@Bean
		@Primary
		@DependsOn("demoMarker")
		@org.springframework.core.annotation.Order(5)
		@ConditionalOnClass(String.class)                                         // Spring Boot
		@ConditionalOnMissingBean(DemoService.class)                              // Spring Boot
		@ConditionalOnProperty(name = "demo.annotation.test", havingValue = "true") // Spring Boot
		DemoService demoService() {
			return new DemoService();
		}

		@Bean
		@ConditionalOnBooleanProperty(name = "demo.annotation.test")              // Spring Boot
		@ConditionalOnExpression("true")                                          // Spring Boot
		@ConditionalOnJava(value = JavaVersion.SEVENTEEN, range = ConditionalOnJava.Range.EQUAL_OR_NEWER) // Spring Boot
		@ConditionalOnMissingClass("com.example.DoesNotExist")                    // Spring Boot
		@ConditionalOnResource(resources = "classpath:application.properties")    // Spring Boot
		@ConditionalOnThreading(Threading.PLATFORM)                               // Spring Boot
		@ConditionalOnWebApplication(type = Type.ANY)                             // Spring Boot
		Object conditionalDemoBean() {
			return new Object();
		}
	}
}
