package com.example.mast.game.unit;

import com.example.mast.game.name.NameService;
import com.example.mast.mock.MockedData;
import com.example.mast.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UnitProcessor implements UnitService {

    private final NameService nameService;

    @Override
    public void setUpAllUnits(FleetSettings settings, GameState state) {
/*        ArrayList<Unit> firstFleet = new ArrayList<>();
        firstFleet.addAll(createFleet(settings, true));
        firstFleet.addAll(createFleet(settings, false));

        firstFleet.forEach(unit -> NameProcessor.getInstance().getName(unit));
        firstFleet.forEach(unit -> System.out.println(unit.toString()));
        System.out.println(firstFleet.size());
        System.out.println("Setting up all units with the provided settings.");*/
    }

    @Override
    public void createFleets(FleetSettings settings, GameState state) {
        Arrays.stream(Player.values()).forEach(player -> state.getFleets().put(player,create(player,settings)));
        setFortPositions(state.getFleets());
    }

    private List<Unit> create(Player player, FleetSettings settings){
        nameService.generateRandomListName();
        List <Unit> units = new ArrayList<>();
        if(player != Player.NEUTRAL){
            Arrays.stream(settings.getFortifications()).forEach(fortificationType -> units.add(nameService.getName(UnitFactory.create(player,fortificationType))));
            Arrays.stream(settings.getVessels()).forEach(vesselType -> units.add(nameService.getName(UnitFactory.create(player,vesselType))));
        }
        return units;
    }

    private void setFortPositions(Map<Player,List<Unit>> fleet) {
        Map<Player, Map<FortificationType, Stack<Coordinates>>> positions = new HashMap<>(MockedData.STANDARD_FORT_POSITIONS);

        fleet.forEach((player, units) -> {
            switch (player){
                case FIRST, SECOND ->
                        units.stream().filter(unit -> unit instanceof Fortification).map(unit -> (Fortification) unit).forEach(fortification -> {
                            switch (fortification.getFortificationType()){
                                case ROYAL_PORT -> fortification.setPosition(positions.get(player).get(FortificationType.ROYAL_PORT).pop());
                                case FIRST_LINE_FORT -> fortification.setPosition(positions.get(player).get(FortificationType.FIRST_LINE_FORT).pop());
                                case SECOND_LINE_FORT -> fortification.setPosition(positions.get(player).get(FortificationType.SECOND_LINE_FORT).pop());
                            }

                        });
            }
        });
    }
}
