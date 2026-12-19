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
        Stack<Coordinates> c = new Stack<>();
        fleet.forEach((player, units) -> {
            switch (player){
                case FIRST -> //c.addAll(MockedData.FIRST_PLAYER_FORT_POSITIONS);
                        units.stream().filter(unit -> unit instanceof Fortification).map(unit -> (Fortification) unit).forEach(fortification -> {
                            switch (fortification.getFortificationType()){
                                case ROYAL_PORT -> {
                                    c.addAll(MockedData.FIRST_PLAYER_FORT_POSITIONS.get(FortificationType.ROYAL_PORT));
                                    fortification.setPosition(c.pop());
                                }
                                case FIRST_LINE_FORT -> {
                                    c.addAll(MockedData.FIRST_PLAYER_FORT_POSITIONS.get(FortificationType.FIRST_LINE_FORT));
                                    fortification.setPosition(c.pop());
                                }
                                case SECOND_LINE_FORT -> {
                                    c.addAll(MockedData.FIRST_PLAYER_FORT_POSITIONS.get(FortificationType.SECOND_LINE_FORT));
                                    fortification.setPosition(c.pop());
                                }
                            }

                        });
                case SECOND -> //c.addAll(MockedData.SECOND_PLAYER_FORT_POSITIONS);
                        units.stream().filter(unit -> unit instanceof Fortification).map(unit -> (Fortification) unit).forEach(fortification -> {
                            switch (fortification.getFortificationType()){
                                case ROYAL_PORT -> {
                                    c.addAll(MockedData.SECOND_PLAYER_FORT_POSITIONS.get(FortificationType.ROYAL_PORT));
                                    fortification.setPosition(c.pop());
                                }
                                case FIRST_LINE_FORT -> {
                                    c.addAll(MockedData.SECOND_PLAYER_FORT_POSITIONS.get(FortificationType.FIRST_LINE_FORT));
                                    fortification.setPosition(c.pop());
                                }
                                case SECOND_LINE_FORT -> {
                                    c.addAll(MockedData.SECOND_PLAYER_FORT_POSITIONS.get(FortificationType.SECOND_LINE_FORT));
                                    fortification.setPosition(c.pop());
                                }
                            }
                        });
            }
        });
    }
}
