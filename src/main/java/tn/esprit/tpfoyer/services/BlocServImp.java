package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.DTO.BlocDto;
import tn.esprit.tpfoyer.Mappers.BlocMapper;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.repositories.BlocRepository;
import tn.esprit.tpfoyer.repositories.FoyerRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServImp implements IBlocService{

    private final FoyerRepository foyerRepository;
    BlocRepository blocRepository;
    @Override
    public List<Bloc> retrieveAllBloc() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc retrieveBloc(Long idBloc) {
        return blocRepository.findById(idBloc).get();
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return blocRepository.save(b);
    }

    @Override
    public void removeBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    public BlocDto getBloc(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElseThrow(()-> new RuntimeException("Bloc not found"));
        return convertToDto(bloc);
    }

    private BlocDto convertToDto(Bloc bloc) {
        BlocDto dto = new BlocDto();
        dto.setNomBloc(bloc.getNomBloc());
        dto.setCapacityBloc(bloc.getCapacityBloc());
        return dto;

    }
    @Override
    public Bloc addBlocEtFoyer(Bloc b) {
        Foyer foyer = b.getFoyer();
        if (foyer != null) {
            foyer = foyerRepository.save(foyer);
            b.setFoyer(foyer);
        }
        return blocRepository.save(b);
    }


   // @Override
   // public Bloc addBlocEtFoyer(Bloc b) {
   //     return blocRepository.save(b);
   // }

    @Override
    public void affecterBlocEtFoyer(Long idBloc, Long idFoyer) {
        Bloc bloc = blocRepository.findById(idBloc).get();
        Foyer foyer = foyerRepository.findById(idFoyer).get();
        bloc.setFoyer(foyer);
        blocRepository.save(bloc);
    }

    @Override
    public void desaffecterBlocFromFoyer(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).get();
        bloc.setFoyer(null);
        blocRepository.save(bloc);

    }



}
