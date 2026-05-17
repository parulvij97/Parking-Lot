import controllers.TicketController;
import models.ParkingLot;
import repositories.GateRepository;
import repositories.ParkingLotRepository;
import repositories.TicketRepository;
import repositories.VehicleRepository;
import services.TicketService;

public class Main {
    public static void main(String[] args) {
        GateRepository gateRepository = new GateRepository();
        TicketRepository ticketRepository = new TicketRepository();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        TicketService ticketService = new TicketService(gateRepository, vehicleRepository, parkingLotRepository,ticketRepository);
        TicketController ticketController = new TicketController(ticketService);
    }
}
// in coding rounds if we are not using any framework like springboot or so we have to make this main class
// in that first we create the objects of repos(basically we inject dependencies) thn craete the service object and then ticket controller object
// and then maybe call the method on this ticket controller object
// public void populateDummyData() {
//    Gate entryGate = new Gate();
//    entryGate.setId(1L);
//    entryGate.setType(GateType.ENTRY);
//
//    Gate exitGate = new Gate();
//    exitGate.setId(2L);
//    exitGate.setType(GateType.EXIT);
//
//    gates.put(1L, entryGate);
//    gates.put(2L, exitGate);
//}  we do something like this storing fake objects just to run this that code is working
// if interviewers say
// sir said u can add ur method sin the repository class like public void populateDummyData(){
// add the data to that hashmap and when u are creating this repository then u can call this method
// we do this way , also to add to run it we have to call ticketcontroller.issueticket pass dto to it
/*public static void main(String[] args) {

    GateRepository gateRepository = new GateRepository();
    ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
    VehicleRepository vehicleRepository = new VehicleRepository();
    TicketRepository ticketRepository = new TicketRepository();

    // 👇 THIS IS IMPORTANT
    gateRepository.populateDummyData();
    parkingLotRepository.populateDummyData(gateRepository);
}*/
// This ensures repositories are not empty when services start using them.
// public class GateRepository {
//
//    private Map<Long, Gate> gates = new HashMap<>();
//    private long nextId = 1;
//
//    public Gate save(Gate gate) {
//        if (gate.getId() == null) {
//            gate.setId(nextId++);
//        }
//        gates.put(gate.getId(), gate);
//        return gate;
//    }
//
//    public void populateDummyData() {
//        Gate entryGate = new Gate();
//        entryGate.setType(GateType.ENTRY);
//        save(entryGate); // 👈 use save()
//
//        Gate exitGate = new Gate();
//        exitGate.setType(GateType.EXIT);
//        save(exitGate);
//    }
//}
// 🔑 Key point
//Inside populateDummyData() you should call save(), not map.put() directly.
// we do something like this to save parking lot object in db
/* public void populateDummyData(GateRepository gateRepository) {

    ParkingLot lot = new ParkingLot();   // create parking lot
    lot.setName("Test Lot");             // simple field

    List<Gate> gates = new ArrayList<>(); // dependency field
    gates.add(gateRepository.findById(1L).get());
    gates.add(gateRepository.findById(2L).get());

    lot.setGates(gates);                 // set dependency

    save(lot);                            // save in map
}
 */
// 🔑 The core idea (this is the key)
//
//When populating dummy data, look at the ATTRIBUTES of the class you are creating.
//If an attribute is another entity, that entity must already exist.
//
//That’s it. Nothing more complicated.
//
//Step 1: Look at ParkingLot class
//
//Mentally (or in code), you see something like:
//
//class ParkingLot {
//    private Long id;
//    private String name;
//    private List<Gate> gates;
//}
//
//Now ask yourself:
//
//❓ What fields does ParkingLot need?
//
//name → simple → you can set it directly
//
//gates → this is a dependency ❗
//
//So you cannot create a valid ParkingLot unless you already have Gate objects.
//
//Step 2: Where do Gate objects come from?
//
//From where?
//
//👉 GateRepository
//
//Because:
//
//GateRepository is the “database” of gates
//
//It already created and stored Gate objects
//
//Those are the SAME Gate objects used everywhere
//
//So naturally:
//
//“To populate ParkingLot, I need access to GateRepository.”
//
//That’s why the method signature becomes:
//
//public void populateDummyData(GateRepository gateRepository)
//Step 3: What happens inside populateDummyData
//
//Now read this code with that mindset:
//
//public void populateDummyData(GateRepository gateRepository) {
//
//    ParkingLot lot = new ParkingLot();   // create parking lot
//    lot.setName("Test Lot");             // simple field
//
//    List<Gate> gates = new ArrayList<>(); // dependency field
//    gates.add(gateRepository.findById(1L).get());
//    gates.add(gateRepository.findById(2L).get());
//
//    lot.setGates(gates);                 // set dependency
//
//    save(lot);                            // save in map
//}
//What’s really happening here (English):
//
//“Create a parking lot”
//
//“Fetch already-created gate objects”
//
//“Attach them to parking lot”
//
//“Save parking lot”
//
//Exactly like a real database setup.
//
//Step 4: The GENERAL RULE (remember this)
//
//Whenever you write populateDummyData() for any class:
//
//Ask these 2 questions:
//
//What fields does this class have?
//
//Which of those fields are other entities?
//
//For every entity field:
//👉 You must fetch it from its repository.
//
//Step 5: Apply this rule everywhere
//For ParkingLot → needs Gate → pass GateRepository
//For Ticket → needs Gate, Vehicle, ParkingSpot → pass their repositories
//For Invoice → needs Ticket, Gate → pass their repositories
//
//That’s how dependencies are discovered, not guessed.
//
//Step 6: Why this is NOT “extra work”
//
//You might feel:
//
//“This seems like a lot of thinking”
//
//But actually:
//
//This is exactly how real systems work
//
//Databases enforce this automatically
//
//You’re just doing it manually for interviews
//
//Interviewers LOVE this thinking.
//
//One-line takeaway (very important)
//
//Look at a class’s attributes.
//If an attribute is another entity, its repository is a dependency.
//
//That’s the entire logic.
//
//You were already thinking correctly — this explanation just gave structure to your thought.
//
//i didnt undertsad this loine
//public void populateDummyData(GateRepository gateRepository) {
//
//    ParkingLot lot = new ParkingLot();
//    lot.setName("Test Lot");
//
//    List<Gate> gates = new ArrayList<>();
//    gates.add(gateRepository.findById(1L).get());
//    gates.add(gateRepository.findById(2L).get());
//
//    lot.setGates(gates);
//
//    save(lot);
//}
// gates.add(gateRepository.findById(1L).get());
//    gates.add(gateRepository.findById(2L).get());
//what it means and we are calling this method only why as lets say we have 2 methods save and findby id and lets say other 1-2 methods more so how we decide which method we call and if we call find by id then we have to pass the same id by which we saving it in the gate repository map why .get(0 if we dont use it then what happenes
//
//Perfect — this is the exact right confusion to have 👍
//Let’s slow this down and explain only those two lines, very literally, no assumptions.
//
//The two lines you don’t understand
//gates.add(gateRepository.findById(1L).get());
//gates.add(gateRepository.findById(2L).get());
//
//I’ll explain:
//
//What each part means
//
//Why we call findById
//
//Why we pass 1L, 2L
//
//Why .get() is needed
//
//What happens if we don’t do this
//
//1️⃣ Break the line into pieces
//Full line
//gates.add(gateRepository.findById(1L).get());
//Read it in English:
//
//“Find the Gate with ID = 1 from GateRepository,
//take the Gate object out of Optional,
//and add that Gate object into the gates list.”
//
//That’s literally all it means.
//
//2️⃣ Why do we call findById() here?
//
//Because ParkingLot needs Gate OBJECTS, not IDs.
//
//Look at ParkingLot:
//
//class ParkingLot {
//    List<Gate> gates;
//}
//
//Not:
//
//List<Long> gateIds;
//
//So:
//
//You cannot do gates.add(1L)
//
//You must add the actual Gate object
//
//Where are Gate objects stored?
//👉 GateRepository
//
//So the only correct way is:
//
//Gate gate = gateRepository.findById(id)
//3️⃣ Why pass 1L and 2L?
//
//Because earlier, during dummy data setup, we did something like:
//
//Gate g1 = new Gate(); // id = 1
//Gate g2 = new Gate(); // id = 2
//gateRepository.save(g1);
//gateRepository.save(g2);
//
//So we know:
//
//Gate with ID 1 exists
//
//Gate with ID 2 exists
//
//That’s why we use the same IDs.
//
//This is exactly how foreign keys work in databases.
//
//4️⃣ Why do we call .get()?
//
//findById() returns:
//
//Optional<Gate>
//
//Optional means:
//
//“Gate may or may not exist.”
//
//But during dummy data setup, we are sure it exists.
//
//So we do:
//
//Optional<Gate> opt = gateRepository.findById(1L);
//Gate gate = opt.get();  // give me the Gate object
//If you don’t call .get():
//
//You’d be trying to add an Optional<Gate> to List<Gate>, which is wrong.
//
//5️⃣ What happens if we don’t use .get()?
//
//❌ This will NOT compile:
//
//gates.add(gateRepository.findById(1L)); // Optional<Gate> ≠ Gate
//
//Java will say:
//
//Type mismatch: cannot convert Optional<Gate> to Gate
//
//6️⃣ What if we use .get(0) instead?
//
//❌ That makes no sense here.
//
//Why?
//
//Because:
//
//Optional is NOT a list
//
//Map is NOT a list
//
//IDs are NOT indexes
//
//This is WRONG thinking:
//
//get(0)
//get(1)
//
//That’s list-based thinking.
//
//Repository-based thinking is:
//
//findById(primaryKey)
//7️⃣ How do we decide WHICH repository method to call?
//
//Very simple rule:
//
//Ask yourself:
//
//“What do I already have, and what do I need?”
//
//Situation	Method
//I have ID, need object	findById(id)
//I have object, need to store	save(object)
//I want all objects	findAll()
//I want to update	save(object)
//
//Here:
//
//We have IDs
//
//We need Gate objects
//
//So:
//👉 findById(id)
//
//8️⃣ Why this design is IMPORTANT
//
//Because now:
//
//ParkingLot uses the same Gate objects as repository
//
//Reference equality works
//
//contains(gate) works
//
//No duplicate Gate objects
//
//This avoids subtle bugs.
//
//Final one-line takeaway (VERY IMPORTANT)
//
//ParkingLot does not create Gates.
//It asks GateRepository for existing Gates by ID.
//
//Once this clicks, repositories will feel natural instead of confusing.
//
//If you want, next I can:
//
//rewrite this in even simpler pseudo-code
//
//or draw a mental diagram
//
//or show the WRONG way and why it breaks
//👉 GateRepository
//
//Because:
//
//GateRepository is the “database” of gates
//
//It already created and stored Gate objects
//
//Those are the SAME Gate objects used everywhere
//
//So naturally:
//
//“To populate ParkingLot, I need access to GateRepository.”
//
//That’s why the method signature becomes:
//
//public void populateDummyData(GateRepository gateRepository)
//7️⃣ How do we decide WHICH repository method to call?
//
//Very simple rule:
//
//Ask yourself:
//
//“What do I already have, and what do I need?”
//
//Situation	Method
//I have ID, need object	findById(id)



