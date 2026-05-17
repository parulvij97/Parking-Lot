package repositories;

import models.Gate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GateRepository {
    private Map<Long,Gate> gates=new HashMap<>();

    public Optional<Gate> findById(Long gateId) {
        if(gates.containsKey(gateId)){
            return Optional.of(gates.get(gateId));
        }
        return Optional.empty();

    }
}
/*public class GateRepository {
    private Map<Long, Gate> map = new HashMap<>();
    private long nextId = 1;

    public Gate save(Gate gate) {
        gate.setId(nextId);
        map.put(nextId, gate);
        nextId++;
        return gate;
    }
}*/  //-- just for understand purpose i have written like how we will do
// We are using maps here because the key of the map can serve as the database primary key and the value will be the repository that
// you are using that is the Gate
