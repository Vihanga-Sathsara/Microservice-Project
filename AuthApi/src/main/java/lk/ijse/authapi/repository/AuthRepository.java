//package lk.ijse.authapi.repository;
//
//import lk.ijse.authapi.model.AuthModel;
//import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
//import reactor.core.publisher.Mono;
//
//public interface AuthRepository extends ReactiveMongoRepository<AuthModel, String> {
//    Mono<AuthModel> findByUsername(String username);
//}
