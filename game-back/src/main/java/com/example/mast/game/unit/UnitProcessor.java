package com.example.mast.game.unit;

import com.example.mast.game.name.NameService;
import com.example.mast.mock.MockedData;
import com.example.mast.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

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
    //TODO split methods on smaller and logically divided remove global "setUpALL.." avoid injections of other services
    @Override
    public void createFleets(FleetSettings settings, GameState state) {
        nameService.generateRandomListName();
        Arrays.stream(Player.values()).forEach(player -> state.getFleets().put(player,create(player,settings)));
        setFortPositions(state.getFleets());
    }

    @Override
    public void setVessels(GameState state) {
        //Stack<Vessel> vessels = new Stack<>();
        state.getFleets().forEach((player, units) -> {
            List <Vessel> vessels;
           vessels = units.stream().filter(Vessel.class::isInstance).map(Vessel.class::cast).collect(Collectors.toCollection(ArrayList::new));
           units.stream().filter(Fortification.class::isInstance).map(Fortification.class::cast).forEach(fortification -> {
               switch (fortification.getFortificationType()){
                   case FIRST_LINE_FORT -> {
                       for(int i = 0; i<4; i++ ){
                           int rnd = (int) (Math.random()*vessels.size());
                           Vessel v = vessels.get(rnd);
                           v.setPosition(fortification.getPort().get(i));
                           vessels.remove(rnd);
                       }
                   }
                   case SECOND_LINE_FORT -> {
                       if(fortification.getPort().size()>5){
                           int rnd = (int) (Math.random()*vessels.size());
                           Vessel v = vessels.get(rnd);
                           v.setPosition(fortification.getPort().getLast());
                           vessels.remove(rnd);
                       }
                       for(int i = 0; i<5; i++ ){
                           int rnd = (int) (Math.random()*vessels.size());
                           Vessel v = vessels.get(rnd);
                           v.setPosition(fortification.getPort().get(i));
                           vessels.remove(rnd);
                       }
                   }
               }
           });
        });
    }

    private List<Unit> create(Player player, FleetSettings settings){
        //nameService.generateRandomListName();
        List <Unit> units = new ArrayList<>();
        if(player != Player.NEUTRAL){
            Arrays.stream(settings.getFortifications()).forEach(fortificationType -> units.add(nameService.getName(UnitFactory.create(player,fortificationType))));
            Arrays.stream(settings.getVessels()).forEach(vesselType -> units.add(nameService.getName(UnitFactory.create(player,vesselType))));
        }
        return units;
    }

    private void setFortPositions(Map<Player,List<Unit>> fleets) {

        fleets.forEach(((player, units) -> {
            if(player == Player.NEUTRAL) {
                return;
            }
            Map<FortificationType,Stack<Coordinates>> free = new EnumMap<>(FortificationType.class);
            MockedData.STANDARD_FORT_POSITIONS.get(player).forEach((type,list)->{
                Stack<Coordinates> stack = new Stack<>();
                stack.addAll(list);
                free.put(type,stack);
            });

            units.stream()
                    .filter(Fortification.class::isInstance)
                    .map(Fortification.class::cast)
                    .forEach(fortification -> fortification.setPosition(free.get(fortification.getFortificationType()).pop()));
        }));
    }
}
