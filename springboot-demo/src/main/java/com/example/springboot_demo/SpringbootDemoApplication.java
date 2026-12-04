/*
Annotations count

Category	Count
Spring Boot	29
Other Spring (Framework, Data, AOP, JMX, cache, resilience)	70
Jakarta (persistence, validation, annotation)	41
Java built-in	9
Custom (defined in the file)	4
Total	153
 */
package com.example.springboot_demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Priority;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.annotation.Reflective;
import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.actuate.endpoint.annotation.DeleteOperation;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnCloudPlatform;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.autoconfigure.condition.ConditionalOnJava;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWarDeployment;
import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnResource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnSingleCandidate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnThreading;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWarDeployment;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.cloud.CloudPlatform;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.boot.system.JavaVersion;
import org.springframework.boot.thread.Threading;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.EnableMBeanExport;
import org.springframework.context.annotation.Fallback;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.ImportRuntimeHints;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.context.annotation.Role;
import org.springframework.context.annotation.Scope;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.AliasFor;
import org.springframework.core.annotation.Order;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.jmx.export.annotation.ManagedResource;
import org.springframework.jmx.support.RegistrationPolicy;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Indexed;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.support.AbstractPlatformTransactionManager;
import org.springframework.transaction.support.DefaultTransactionStatus;
import org.springframework.validation.annotation.Validated;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.time.Instant;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

// ============================================================================
// Java meta-annotations: a repeatable custom annotation
// ============================================================================
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(DemoTags.class)
@interface DemoTag {
    String value();
}

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface DemoTags {
    DemoTag[] value();
}

// ============================================================================
// Main class. Non-web app: no web starter, no controllers, no web-only
// annotations. Conditions live on bean methods, never on this class, because
// a failed condition here skips the whole application.
// ============================================================================
@SpringBootApplication
@SpringBootConfiguration
@EnableAutoConfiguration
@AutoConfigurationPackage
@ConfigurationPropertiesScan
@EnableConfigurationProperties(SpringbootDemoApplication.DemoProperties.class)
@ImportRuntimeHints(SpringbootDemoApplication.DemoRuntimeHints.class)
@ImportResource(locations = {})
@Configuration
@ComponentScans({
        @ComponentScan(
                basePackages = "com.example.springboot_demo",
                excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = SpringbootDemoApplication.ExcludedMarker.class)
        )
})
@EnableAsync
@EnableScheduling
@EnableTransactionManagement
@EnableCaching
@CacheConfig(cacheNames = "demoStatusCache")
@EnableMBeanExport(registration = RegistrationPolicy.IGNORE_EXISTING)
@EnableAspectJAutoProxy(proxyTargetClass = true)
@EnableResilientMethods
@EnableJpaRepositories(considerNestedRepositories = true)
@EnableJpaAuditing
@Import({
        SpringbootDemoApplication.ConditionalBeans.class,
        SpringbootDemoApplication.Interviews.class,
        SpringbootDemoApplication.LifecycleReporter.class,
        SpringbootDemoApplication.DemoRepository.class
})
@PropertySources({
        @PropertySource(value = "classpath:application.properties", ignoreResourceNotFound = true),
        @PropertySource(value = "classpath:demo-extra.properties", ignoreResourceNotFound = true)
})
@Role(BeanDefinition.ROLE_APPLICATION)
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
@Lazy(false)
@Primary
@Indexed
@Priority(1)
@DemoTag("boot")
@DemoTag("threads")
@Description("Non-web Spring Boot demo covering as many annotations as possible")
@Order(0)
public class SpringbootDemoApplication {

    // ------------------------------------------------------------------ injection styles
    @Value("${demo.audit.tag:audit-v1}")
    String injectedAuditTag;

    @Autowired
    @Qualifier("demoAuditTag")
    String qualifiedAuditTag;

    @Resource(name = "demoAuditTag")
    @Nullable
    String resourceAuditTag;

    @Value("#{systemProperties['java.version']}")
    String javaVersion;

    @Nullable
    DemoRepository injectedRepository;

    @Autowired(required = false)
    void setInjectedRepository(DemoRepository repository) {
        this.injectedRepository = repository;
    }

    public static void main(String[] args) throws InterruptedException {
        Interviews.Threads();
        Interviews.java8();
        Interviews.collections();
        Interviews.linkedList();
        Interviews.optional();
        SpringApplication.run(SpringbootDemoApplication.class, args);
    }

    // ------------------------------------------------------------------ @Bean methods
    // static: created without instantiating this class, which avoids the circular reference
    @Bean("demoAuditTag")
    @NonNull
    static String demoAuditTag() {
        return "audit-v1";
    }

    @Bean("demoStatusMessage")
    @DependsOn("demoAuditTag")
    @Description("Greeting read from demo.greeting")
    String demoStatusMessage(@Value("${demo.greeting:Spring Boot demo ready}") @NonNull String greeting) {
        return greeting;
    }

    // Spring Boot's cache auto-config backs off when this exists
    @Bean
    @ConditionalOnMissingBean(CacheManager.class)
    static CacheManager cacheManager() {
        return new ConcurrentMapCacheManager();
    }

    // The transaction manager comes from spring-boot-starter-data-jpa.

    @Bean(initMethod = "open", destroyMethod = "close")
    LegacyResource legacyResource() {
        return new LegacyResource();
    }

    @Bean
    @Order(1)
    CommandLineRunner demoCommandLineRunner(GreetingService greetingService,
                                            Interviews interviews,
                                            ClockService clockService,
                                            @Lazy ExpensiveBean expensiveBean) {
        return args -> {
            System.out.println("[runner] tags: " + injectedAuditTag + ", " + qualifiedAuditTag + ", "
                    + resourceAuditTag + " | java " + javaVersion);
            System.out.println("[runner] repository: "
                    + (injectedRepository != null ? injectedRepository.currentTag() : "none"));

            System.out.println("[runner] greet #1: " + greetingService.greet("Spring"));
            System.out.println("[runner] greet #2 (cached): " + greetingService.greet("Spring"));
            System.out.println("[runner] fancy: " + greetingService.fancy("Spring"));
            System.out.println("[runner] refresh: " + greetingService.refresh("Spring"));
            System.out.println("[runner] reset: " + greetingService.reset("Spring"));
            greetingService.clearAll();

            greetingService.processInTransaction("hello from a transaction");
            System.out.println("[runner] readOnly: " + greetingService.readOnlyLookup());
            greetingService.greetAsync("async").thenAccept(r -> System.out.println("[runner] " + r));
            System.out.println("[runner] retryable: " + greetingService.unreliable());
            System.out.println("[runner] concurrency-limited: " + greetingService.limited());

            System.out.println("[runner] @Lookup tag: " + interviews.lookupAuditTag()
                    + " | prototype ids " + interviews.newCounter().id() + ", " + interviews.newCounter().id());
            System.out.println("[runner] custom stereotype: " + clockService.now());
            System.out.println("[runner] @Lazy bean: " + expensiveBean.describe());

            try {
                greetingService.greet(" ");
            } catch (Exception ex) {
                System.out.println("[runner] method validation rejected blank name: " + ex.getClass().getSimpleName());
            }
        };
    }

    // ================================================================== JPA / H2 runner
    @Bean
    @Order(3)
    CommandLineRunner jpaDemoRunner(LibraryService library, AuthorRepository authors) {
        return args -> runJpaDemo(library, authors);
    }

    /** The JPA demo steps, kept in their own method. Output goes to System.out. */
    static void runJpaDemo(LibraryService library, AuthorRepository authors) {
        System.out.println("================jpa / h2====================");

        Long orwell = library.addAuthor("George Orwell", "London");
        Long herbert = library.addAuthor("Frank Herbert", "Tacoma");

        Long bookId = library.addBook(orwell, "1984", Book.Genre.FICTION);
        library.addBook(herbert, "Dune", Book.Genre.SCIENCE);
        library.tagBook(bookId, "dystopia", "classic");
        library.addMagazine("Time", 42);

        System.out.println("[jpa] all titles: " + library.titles());
        System.out.println("[jpa] @NamedQuery Book.findByTitle: " + library.titlesNamed("1984"));
        System.out.println("[jpa] @EntityGraph + @Query: " + library.withAuthorAndTags());
        System.out.println("[jpa] @Modifying rows updated: " + library.shortenSummary(bookId, "A dystopian novel"));
        System.out.println("[jpa] native count: " + library.countAuthorsNative());
        System.out.println("[jpa] @Query LIKE 'Or%': "
                + authors.search("Or%").stream().map(Author::getName).toList());

        library.writeAuditLog("demo data loaded");

        try {
            library.addThenFail();
        } catch (Exception e) {
            System.out.println("[jpa] rollbackFor triggered: " + e.getMessage());
        }
        System.out.println("[jpa] authors after rollback (expect 2): " + authors.count());
    }

    @Bean
    @Order(2)
    ApplicationRunner demoApplicationRunner() {
        return args -> System.out.println("[app-runner] option names: " + args.getOptionNames());
    }

    @EventListener
    void onApplicationStarted(ApplicationStartedEvent event) {
        System.out.println("[event] ApplicationStartedEvent");
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION, fallbackExecution = true)
    void onTransactionCompletion(ApplicationReadyEvent event) {
        System.out.println("[event] ApplicationReadyEvent via @TransactionalEventListener(fallbackExecution)");
    }

    // ================================================================== custom annotations
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @Documented
    public @interface Audited {
        String value() default "";
    }

    /** Composed stereotype: a @Service with an aliased value attribute */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Documented
    @Service
    public @interface DemoComponent {
        @AliasFor(annotation = Service.class, attribute = "value")
        String value() default "";
    }

    static class AlwaysTrueCondition implements Condition {
        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            return true;
        }
    }

    // ================================================================== configuration properties
    @ConfigurationProperties(prefix = "app.demo")
    @Validated
    public record DemoProperties(@DefaultValue("springboot-demo") @NotBlank String name,
                                 @DefaultValue("true") boolean enabled) {
    }

    // ================================================================== conditional beans
    // Each condition sits on its own bean method. A failed condition only skips that bean.
    @Configuration(proxyBeanMethods = false)
    static class ConditionalBeans {

        @Bean
        @ConditionalOnClass(name = "java.lang.String")
        String onClassMarker() {
            return "on-class";
        }

        @Bean
        @ConditionalOnMissingClass("com.example.DoesNotExist")
        String onMissingClassMarker() {
            return "on-missing-class";
        }

        @Bean
        @ConditionalOnBean(DemoRepository.class)
        String onBeanMarker() {
            return "on-bean";
        }

        @Bean
        @ConditionalOnMissingBean(name = "customDemoOverrideBean")
        String onMissingBeanMarker() {
            return "on-missing-bean";
        }

        @Bean
        @ConditionalOnSingleCandidate(DemoRepository.class)
        String singleCandidateMarker() {
            return "single-candidate";
        }

        @Bean("stringBatchHolder")
        @ConditionalOnBean(type = "java.lang.String", parameterizedContainer = List.class)
        @ConditionalOnSingleCandidate(String.class)
        List<String> stringBatchHolder() {
            return List.of("audit-v1");
        }

        @Bean
        @ConditionalOnProperty(prefix = "app.demo", name = "enabled", havingValue = "true", matchIfMissing = true)
        String onPropertyMarker() {
            return "on-property";
        }

        @Bean
        @ConditionalOnBooleanProperty(prefix = "app.demo", name = "enabled", matchIfMissing = true)
        String onBooleanPropertyMarker() {
            return "on-boolean-property";
        }

        @Bean
        @ConditionalOnExpression("${app.demo.enabled:true}")
        String onExpressionMarker() {
            return "on-expression";
        }

        @Bean
        @ConditionalOnJava(value = JavaVersion.SEVENTEEN, range = ConditionalOnJava.Range.EQUAL_OR_NEWER)
        String onJavaMarker() {
            return "java-17+";
        }

        @Bean
        @ConditionalOnThreading(Threading.PLATFORM)
        String platformThreadFlag() {
            return "platform-threads";
        }

        @Bean("virtualThreadFlag")
        @ConditionalOnThreading(Threading.VIRTUAL)
        String virtualThreadFlag() {
            return "virtual-enabled";
        }

        @Bean("nonWebFallbackMarker")
        @ConditionalOnNotWebApplication
        String nonWebFallbackMarker() {
            return "non-web";
        }

        @Bean
        @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
        String servletWebMarker() {
            return "servlet-web (should never appear in this app)";
        }

        @Bean
        @ConditionalOnWarDeployment
        String warMarker() {
            return "war";
        }

        @Bean
        @ConditionalOnNotWarDeployment
        String jarMarker() {
            return "jar";
        }

        @Bean
        @ConditionalOnCloudPlatform(CloudPlatform.KUBERNETES)
        String kubernetesMarker() {
            return "kubernetes";
        }

        @Bean
        @ConditionalOnResource(resources = "classpath:application.properties")
        String onResourceMarker() {
            return "has-application-properties";
        }

        @Bean
        @Conditional(AlwaysTrueCondition.class)
        String customConditionMarker() {
            return "custom-condition";
        }

        @Bean
        @Profile("dev")
        String devOnlyMarker() {
            return "dev";
        }

        @Bean
        @Profile("!dev")
        String nonDevMarker() {
            return "not-dev";
        }
    }

    // ================================================================== AOT hints
    static final class ExcludedMarker {
    }

    static class DemoRuntimeHints implements RuntimeHintsRegistrar {
        @Override
        @SuppressWarnings("NullableProblems")
        public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
            hints.reflection().registerType(SpringbootDemoApplication.class);
        }
    }

    // ================================================================== stereotypes & scopes
    @Repository
    public static class DemoRepository {
        @Reflective
        public String currentTag() {
            return "repo-ready";
        }
    }

    @DemoComponent("clockService")
    public static class ClockService {
        public String now() {
            return LocalTime.now().toString();
        }
    }

    @Component
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public static class PrototypeCounter {
        private final String id = UUID.randomUUID().toString().substring(0, 8);

        public String id() {
            return id;
        }
    }

    @Component
    @Lazy
    public static class ExpensiveBean {
        @PostConstruct
        void init() {
            System.out.println("[lazy] ExpensiveBean created on first use");
        }

        public String describe() {
            return "expensive bean ready";
        }
    }

    public static class LegacyResource {
        public void open() {
            System.out.println("[bean] LegacyResource initMethod");
        }

        public void close() {
            System.out.println("[bean] LegacyResource destroyMethod");
        }
    }

    // ================================================================== @Primary / @Fallback / @Qualifier
    public interface GreetingFormatter {
        String format(String name);
    }

    @Component
    @Primary
    public static class UpperGreetingFormatter implements GreetingFormatter {
        public String format(String name) {
            return "HELLO, " + name.toUpperCase() + "!";
        }
    }

    @Component
    @Fallback
    public static class PlainGreetingFormatter implements GreetingFormatter {
        public String format(String name) {
            return "Hello, " + name;
        }
    }

    @Component("fancyFormatter")
    @Qualifier("fancy")
    public static class FancyGreetingFormatter implements GreetingFormatter {
        public String format(String name) {
            return "*** Greetings, " + name + " ***";
        }
    }

    // ================================================================== service: cache / tx / async / retry / validation
    @RegisterReflectionForBinding(DemoEvent.class)
    public record DemoEvent(String message) {
    }

    @Service
    @Validated
    @CacheConfig(cacheNames = "greetings")
    public static class GreetingService {
        private final GreetingFormatter formatter;
        private final GreetingFormatter fancyFormatter;
        private final ApplicationEventPublisher publisher;
        private final DemoProperties properties;
        private final AtomicInteger attempts = new AtomicInteger();

        public GreetingService(GreetingFormatter formatter,
                               @Qualifier("fancy") GreetingFormatter fancyFormatter,
                               ApplicationEventPublisher publisher,
                               DemoProperties properties) {
            this.formatter = formatter;
            this.fancyFormatter = fancyFormatter;
            this.publisher = publisher;
            this.properties = properties;
        }

        @Audited("greet")
        @Cacheable(key = "#p0")
        public String greet(@NotBlank String name) {
            System.out.println("[service] computing greeting (cache miss) for " + name);
            return formatter.format(name) + " from " + properties.name();
        }

        public String fancy(String name) {
            return fancyFormatter.format(name);
        }

        @CachePut(key = "#p0")
        public String refresh(String name) {
            return formatter.format(name);
        }

        @CacheEvict(allEntries = true)
        public void clearAll() {
            System.out.println("[service] cache cleared");
        }

        @Caching(evict = @CacheEvict(key = "#p0"), put = @CachePut(key = "#p0"))
        public String reset(String name) {
            return formatter.format(name);
        }

        @Transactional
        public void processInTransaction(String message) {
            publisher.publishEvent(new DemoEvent(message));
        }

        @Transactional(readOnly = true)
        public String readOnlyLookup() {
            return "read-only";
        }

        @Async
        public CompletableFuture<String> greetAsync(String name) {
            return CompletableFuture.completedFuture(
                    "async greeting for " + name + " on " + Thread.currentThread().getName());
        }

        @Retryable
        public String unreliable() {
            if (attempts.incrementAndGet() == 1) {
                throw new IllegalStateException("first attempt fails");
            }
            return "succeeded after " + attempts.get() + " attempts";
        }

        @ConcurrencyLimit(2)
        public String limited() {
            return "at most 2 concurrent callers";
        }
    }

    // ================================================================== events
    @Component
    public static class DemoEventListeners {
        @EventListener(condition = "#p0.message().length() > 0")
        public void onDemoEvent(DemoEvent event) {
            System.out.println("[event] @EventListener: " + event.message());
        }

        @Async
        @EventListener
        public void onDemoEventAsync(DemoEvent event) {
            System.out.println("[event] @Async @EventListener on " + Thread.currentThread().getName());
        }

        @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
        public void afterCommit(DemoEvent event) {
            System.out.println("[event] @TransactionalEventListener AFTER_COMMIT: " + event.message());
        }
    }

    @Component
    public static class LifecycleReporter {
        @EventListener
        public void onReady(ApplicationReadyEvent event) {
            System.out.println("[event] application ready");
        }

        @Scheduled(fixedDelay = 60000L, initialDelay = 60000L)
        public void periodicHeartbeat() {
            System.out.println("[scheduled] heartbeat");
        }

        @Scheduled(fixedRate = 5, initialDelay = 5, timeUnit = TimeUnit.MINUTES)
        public void everyFiveMinutes() {
            System.out.println("[scheduled] every 5 minutes");
        }

        @Scheduled(cron = "0 0 * * * *", zone = "Asia/Kolkata")
        public void hourly() {
            System.out.println("[scheduled] top of the hour");
        }
    }

    // ================================================================== AOP
    @Aspect
    @Component
    @Order(10)
    public static class AuditAspect {
        @Pointcut("within(com.example.springboot_demo..*)")
        public void inApplication() {
        }

        @Before(value = "inApplication() && @annotation(audited)", argNames = "audited")
        public void before(JoinPoint jp, Audited audited) {
            System.out.println("[aop] @Before " + audited.value());
        }

        @Around(value = "inApplication() && @annotation(audited)", argNames = "audited")
        public Object around(ProceedingJoinPoint pjp, Audited audited) throws Throwable {
            long start = System.nanoTime();
            try {
                return pjp.proceed();
            } finally {
                System.out.println("[aop] @Around " + audited.value() + " took " + (System.nanoTime() - start) / 1_000 + " us");
            }
        }

        @After(value = "inApplication() && @annotation(audited)", argNames = "audited")
        public void after(JoinPoint jp, Audited audited) {
            System.out.println("[aop] @After " + audited.value());
        }

        @AfterReturning(pointcut = "inApplication() && @annotation(audited)", returning = "result", argNames = "audited,result")
        public void afterReturning(JoinPoint jp, Audited audited, Object result) {
            System.out.println("[aop] @AfterReturning " + result);
        }

        @AfterThrowing(pointcut = "inApplication() && @annotation(audited)", throwing = "ex", argNames = "audited,ex")
        public void afterThrowing(JoinPoint jp, Audited audited, Throwable ex) {
            System.out.println("[aop] @AfterThrowing " + ex.getClass().getSimpleName());
        }
    }

    // ================================================================== JMX
    @Component
    @ManagedResource(objectName = "com.example.springboot_demo:type=DemoMetrics", description = "Demo counters")
    public static class DemoMetrics {
        private final AtomicLong counter = new AtomicLong();

        public void increment() {
            counter.incrementAndGet();
        }

        @ManagedAttribute(description = "Current counter value")
        public long getCounter() {
            return counter.get();
        }

        @ManagedOperation(description = "Reset the counter")
        public void reset() {
            counter.set(0);
        }
    }

    // ================================================================== Actuator endpoint (JMX: demo)
    @Component
    @Endpoint(id = "demo")
    public static class DemoEndpoint {
        private final Map<String, String> store = new ConcurrentHashMap<>(Map.of("status", "ok"));

        @ReadOperation
        public Map<String, String> all() {
            return store;
        }

        @ReadOperation
        public String one(@Selector String key) {
            return store.getOrDefault(key, "missing");
        }

        @WriteOperation
        public void put(String key, String value) {
            store.put(key, value);
        }

        @DeleteOperation
        public void remove(@Selector String key) {
            store.remove(key);
        }
    }

    // ================================================================== configuration-backed beans (no web)
    @Component
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public static class AppWideCounter {
        private final AtomicLong hits = new AtomicLong();

        public long hit() {
            return hits.incrementAndGet();
        }
    }

    // ================================================================== JPA / H2 (entities, repositories, service)
    @MappedSuperclass
    @EntityListeners(AuditingEntityListener.class)
    public abstract static class BaseEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long id;

        @Version
        Long version;

        @CreatedDate
        Instant createdAt;

        @LastModifiedDate
        Instant updatedAt;

        public Long getId() {
            return id;
        }

        public Long getVersion() {
            return version;
        }

        public Instant getCreatedAt() {
            return createdAt;
        }

        public Instant getUpdatedAt() {
            return updatedAt;
        }
    }

    @Embeddable
    public static class Address {
        @Column(length = 120)
        String street;

        @Column(length = 60)
        String city;

        protected Address() {
        }

        public Address(String street, String city) {
            this.street = street;
            this.city = city;
        }

        @Override
        public String toString() {
            return street + ", " + city;
        }
    }

    @Entity(name = "Author")
    @Table(name = "authors",
            uniqueConstraints = @UniqueConstraint(name = "uk_author_name", columnNames = "name"),
            indexes = @Index(name = "idx_author_city", columnList = "home_city"))
    public static class Author extends BaseEntity {
        @Column(nullable = false, length = 100)
        String name;

        @Embedded
        @AttributeOverrides({
                @AttributeOverride(name = "street", column = @Column(name = "home_street")),
                @AttributeOverride(name = "city", column = @Column(name = "home_city"))
        })
        Address address;

        @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
        List<Book> books = new ArrayList<>();

        @Transient
        String cacheNote = "never stored in the database";

        protected Author() {
        }

        public Author(String name, Address address) {
            this.name = name;
            this.address = address;
        }

        public String getName() {
            return name;
        }

        public Address getAddress() {
            return address;
        }

        public List<Book> getBooks() {
            return books;
        }
    }

    /** Abstract root of a SINGLE_TABLE hierarchy (Book, Magazine). */
    @Entity(name = "Publication")
    @Table(name = "publications")
    @Inheritance(strategy = InheritanceType.SINGLE_TABLE)
    @DiscriminatorColumn(name = "kind", discriminatorType = DiscriminatorType.STRING)
    public abstract static class Publication extends BaseEntity {
        @Column(nullable = false)
        String title;

        protected Publication() {
        }

        protected Publication(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }
    }

    @Entity(name = "Book")
    @DiscriminatorValue("BOOK")
    public static class Book extends Publication {

        public enum Genre { FICTION, SCIENCE, HISTORY }

        @Enumerated(EnumType.STRING)
        @Column(length = 20)
        Genre genre;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "author_id")
        Author author;

        @ManyToMany(cascade = CascadeType.PERSIST)
        @JoinTable(name = "book_tags",
                joinColumns = @JoinColumn(name = "book_id"),
                inverseJoinColumns = @JoinColumn(name = "tag_id"))
        Set<Tag> tags = new HashSet<>();

        @Lob
        @Basic(fetch = FetchType.LAZY)
        String summary;

        protected Book() {
        }

        public Book(String title, Author author, Genre genre) {
            super(title);
            this.author = author;
            this.genre = genre;
            author.getBooks().add(this);
        }

        public Author getAuthor() {
            return author;
        }

        public Genre getGenre() {
            return genre;
        }

        public Set<Tag> getTags() {
            return tags;
        }

        // ---- JPA lifecycle callbacks
        @PrePersist
        void beforeInsert() {
            System.out.println("[jpa] @PrePersist Book '" + title + "'");
        }

        @PostPersist
        void afterInsert() {
            System.out.println("[jpa] @PostPersist Book id=" + id);
        }

        @PreUpdate
        void beforeUpdate() {
            System.out.println("[jpa] @PreUpdate Book id=" + id);
        }

        @PostUpdate
        void afterUpdate() {
            System.out.println("[jpa] @PostUpdate Book id=" + id);
        }

        @PreRemove
        void beforeRemove() {
            System.out.println("[jpa] @PreRemove Book id=" + id);
        }

        @PostRemove
        void afterRemove() {
            System.out.println("[jpa] @PostRemove Book id=" + id);
        }

        @PostLoad
        void afterLoad() {
            System.out.println("[jpa] @PostLoad Book '" + title + "'");
        }
    }

    @Entity(name = "Magazine")
    @DiscriminatorValue("MAGAZINE")
    public static class Magazine extends Publication {
        Integer issueNumber;

        protected Magazine() {
        }

        public Magazine(String title, Integer issueNumber) {
            super(title);
            this.issueNumber = issueNumber;
        }
    }

    @Entity(name = "Tag")
    @Table(name = "tags", uniqueConstraints = @UniqueConstraint(name = "uk_tag_label", columnNames = "label"))
    public static class Tag {
        @Id
        @SequenceGenerator(name = "tag_seq", sequenceName = "tag_seq", allocationSize = 5)
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tag_seq")
        Long id;

        @Column(nullable = false, length = 40)
        String label;

        protected Tag() {
        }

        public Tag(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    public interface AuthorRepository extends JpaRepository<Author, Long> {
        @Query("select a from Author a where a.name like :pattern")
        List<Author> search(@Param("pattern") String pattern);

        @Query(value = "select count(*) from authors", nativeQuery = true)
        long countNative();
    }

    public interface PublicationRepository extends JpaRepository<Publication, Long> {
    }

    public interface BookRepository extends JpaRepository<Book, Long> {
        // Spring Data uses the @NamedQuery "Book.findByTitle" for this method
        List<Book> findByTitle(String title);

        @EntityGraph(attributePaths = {"author", "tags"})
        @Query("select b from Book b")
        List<Book> findAllWithAuthorAndTags();

        @Modifying
        @Query("update Book b set b.summary = :summary where b.id = :id")
        int updateSummary(@Param("id") Long id, @Param("summary") String summary);
    }

    @Service
    public static class LibraryService {
        private final AuthorRepository authors;
        private final BookRepository books;
        private final PublicationRepository publications;

        @Value("${app.demo.shelf:Main}")
        String shelf;

        public LibraryService(AuthorRepository authors, BookRepository books, PublicationRepository publications) {
            this.authors = authors;
            this.books = books;
            this.publications = publications;
        }

        @Transactional
        public Long addAuthor(String name, String city) {
            return authors.save(new Author(name, new Address("1 Main St", city))).getId();
        }

        @Transactional
        public Long addBook(Long authorId, String title, Book.Genre genre) {
            Author author = authors.findById(authorId).orElseThrow();
            return books.save(new Book(title, author, genre)).getId();
        }

        @Transactional
        public Long addMagazine(String title, int issue) {
            return publications.save(new Magazine(title, issue)).getId();
        }

        @Transactional
        public void tagBook(Long bookId, String... labels) {
            Book book = books.findById(bookId).orElseThrow();
            for (String label : labels) {
                book.getTags().add(new Tag(label));
            }
        }

        @Transactional(readOnly = true)
        public List<String> titles() {
            return books.findAll().stream().map(Publication::getTitle).toList();
        }

        @Transactional(readOnly = true)
        public List<String> titlesNamed(String title) {
            return books.findByTitle(title).stream().map(Publication::getTitle).toList();
        }

        @Transactional(readOnly = true)
        public List<String> withAuthorAndTags() {
            return books.findAllWithAuthorAndTags().stream()
                    .map(b -> b.getTitle() + " by " + b.getAuthor().getName() + " tags=" + b.getTags().size())
                    .toList();
        }

        @Transactional(readOnly = true, timeout = 5)
        public long countAuthorsNative() {
            return authors.countNative();
        }

        @Transactional(isolation = Isolation.READ_COMMITTED)
        public int shortenSummary(Long bookId, String summary) {
            return books.updateSummary(bookId, summary);
        }

        @Transactional(propagation = Propagation.REQUIRES_NEW)
        public void writeAuditLog(String message) {
            System.out.println("[audit] (REQUIRES_NEW, shelf=" + shelf + ") " + message);
        }

        // Checked exception + rollbackFor: the author inserted before the throw is rolled back
        @Transactional(rollbackFor = Exception.class)
        public void addThenFail() throws Exception {
            addAuthor("Ghost Writer", "Nowhere");
            throw new Exception("boom - this author should be rolled back");
        }
    }

    // ================================================================== your original core-Java demos
    @Service
    public static class Interviews {
        @PostConstruct
        void init() {
            System.out.println("[lifecycle] Interviews @PostConstruct");
        }

        @PreDestroy
        void cleanup() {
            System.out.println("[lifecycle] Interviews @PreDestroy");
        }

        @Lookup("demoAuditTag")
        public String lookupAuditTag() {
            return null;
        }

        @Lookup
        public PrototypeCounter newCounter() {
            return null;
        }

        @FunctionalInterface
        interface Calculate {
            int operate(int a, int b);
        }

        @Deprecated(since = "1.0")
        static void legacyDemoNote() {
        }

        @SafeVarargs
        static <T> void printVarargs(T... items) {
            for (T item : items) {
                System.out.println(item);
            }
        }

        static void java8() {
            System.out.println("================java8====================");
            Calculate add = (a, b) -> a + b, subtract = (a, b) -> a - b,
                    multiply = (a, b) -> a * b, divide = (a, b) -> a / b;
            System.out.println(add.operate(2, 3));      // 5
            System.out.println(subtract.operate(2, 3)); // -1
            System.out.println(multiply.operate(2, 3)); // 6
            System.out.println(divide.operate(2, 3));   // 0

            Predicate<Integer> p = x -> x > 10;                  // p.test(20)       -> true
            Function<Integer, Integer> f = x -> x * 2;           // f.apply(5)       -> 10
            Consumer<String> c = x -> System.out.println(x);     // c.accept("Java") -> Java
            Supplier<String> s = () -> "Hello Supplier!";        // s.get()          -> Hello Supplier!
            BiFunction<Integer, Integer, Integer> b = (a, x) -> a + x; // b.apply(2, 3) -> 5
            System.out.printf("%s,%s,%s,%s",
                    p.test(100),
                    f.apply(100),
                    s.get(),
                    b.apply(10, 10)
            );
            c.accept("Java!");
        }

        public static void optional() {
            System.out.println("================optional====================");
            Optional<String> name = Optional.of("name");
            name = Optional.ofNullable("name");
            System.out.printf("%s, %s",name,name.orElse(null));
            System.out.println(name.isPresent());
            System.out.println(name.get());
            System.out.println(name.orElseGet(() -> null));
        }

        public static void linkedList() {
            System.out.println("================linkedList====================");
            class ListNode {
                int val;
                ListNode next;

                ListNode() {
                }

                ListNode(int val) {
                    this.val = val;
                }

                ListNode(ListNode next, int val) {
                    this.val = val;
                    this.next = next;
                }
            }

            List<Integer> list = new ArrayList<>(Arrays.asList(1, 4, 3, 2, 5));
            ListNode linked = list.reversed().stream().reduce(
                    (ListNode) null,
                    (next, val) -> new ListNode(next, val),
                    (a, b) -> b
            );
            System.out.println("linked:" + linked);
            System.out.println(
                    Stream.iterate(linked, n -> n != null, n -> n.next).map(n -> n.val).toList()
            );
        }

        static void collections() {
            System.out.println("================collections====================");
            System.out.println(new StringBuilder("Hello strings!!"));
            System.out.println(new StringBuffer("Hello strings!!"));

            List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
            System.out.println(list.get(0));
            list = new LinkedList<>(Arrays.asList(10, 20, 30));
            System.out.println(list.get(0));

            Stack<Integer> list1 = new Stack<>();
            list1.addAll(list);
            System.out.println(list1);
            list1.pop();
            System.out.println(list1);

            Queue<Integer> list2 = new PriorityQueue<>();
            list2.addAll(list1);
            list2 = new ArrayDeque<>();
            list2.poll();
            System.out.println("list2:" + list2);

            Deque<Integer> list3 = new ArrayDeque<>();
            list3.addAll(list2);
            System.out.println("list3.peek():" + list3.peek());
            System.out.println("list3.poll():" + list3.poll());
        }

        // Note: @Async and @Transactional on a static method do nothing, because Spring
        // proxies only intercept instance methods. The working examples are in GreetingService.
        @Async
        @Transactional
        static void Threads() throws InterruptedException {
            main();
            System.out.println("================threads====================");
            System.out.println("Threads static method!!");

            Thread t1 = new Thread(() -> {
                System.out.println(Thread.currentThread());
            });
            Thread t2 = new Thread(() -> {
                System.out.println(Thread.currentThread());
            });
            Thread t3 = Thread.startVirtualThread(() -> {
                System.out.println(Thread.currentThread());
            });
            try (var t4 = Executors.newVirtualThreadPerTaskExecutor()) {
                for (int i = 0; i < 5; i++) {
                    t4.submit(() -> {
                        Thread.startVirtualThread(() -> {
                            System.out.println(Thread.currentThread());
                        });
                        System.out.println(Thread.currentThread());
                    });
                }
            }

            t1.start();
            t2.start();
            t1.join();
            t2.join();
            t3.join();
        }

        public static void main() {
            System.out.println("Threads method!!");
        }
    }
}