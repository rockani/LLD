import com.ani.parkinglot.SlotAssigner;
import com.ani.parkinglot.SlotController;
import com.ani.parkinglot.model.*;
import com.ani.parkinglot.service.PaymentProcessor;
import com.ani.parkinglot.service.impl.PaymentService;
import com.ani.parkinglot.service.impl.UpiPaymentProcessor;
import com.ani.parkinglot.util.TicketGenerator;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ParkingLot parkingLot = new ParkingLot();
        Floor floor = new Floor();
        floor.setFloorId("0");
        Slot slot1 = new Slot(floor.getFloorId(),0);
        Slot slot2 = new Slot(floor.getFloorId(),1);
        Slot slot3 = new Slot(floor.getFloorId(),2);
        Slot slot4 = new Slot(floor.getFloorId(),3);
        floor.setSlots(new ArrayList<>());
        floor.getSlots().add(slot1);
        floor.getSlots().add(slot2);
        floor.getSlots().add(slot3);
        floor.getSlots().add(slot4);
        List<Floor> floors = new ArrayList<>();
        floors.add(floor);
        parkingLot.setFloors(floors);

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType(VehicleType.FourWheeler);
        vehicle.setRegistrationNumber(77675875);
        vehicle.setColour("Black");

        Vehicle vehicle2 = new Vehicle();
        vehicle2.setVehicleType(VehicleType.TwoWheeler);
        vehicle2.setRegistrationNumber(77675878);
        vehicle2.setColour("Black");
        SlotController slotController = new SlotController(vehicle2,parkingLot,new SlotAssigner(parkingLot,vehicle2,null),new Payment(),new PaymentService(new UpiPaymentProcessor()),new TicketGenerator());
        slotController.findParkingSlot();

    }
}