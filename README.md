# README — fraseAmbMesRepeticionsDeLletra

## Descripció

Aquest programa demana a l'usuari una lletra i, a continuació, li permet introduir frases repetidament.  
Després de cada frase, el programa mostra:

- La frase introduïda fins al moment que conté més repeticions de la lletra indicada.
- El nombre de vegades que apareix aquesta lletra en la frase.

El programa finalitza quan l'usuari introdueix la paraula `fi`. Al final, es torna a mostrar la frase amb més repeticions i el recompte final.

El càlcul és independent de majúscules i minúscules: `A` i `a` es compten igual.

## Funcionament

1. L'usuari introdueix una lletra.
2. El programa comença a demanar frases.
3. Després de cada frase:
   - Es compten les repeticions de la lletra en aquesta frase.
   - Si la frase té més repeticions que qualsevol anterior, s'actualitza la frase "guanyadora".
   - Es mostra la frase actual amb més repeticions i el nombre de repeticions de la frase introduïda.
4. Si l'usuari escriu `fi`, el programa acaba i mostra la frase amb més repeticions i el recompte final.

## Exemple d'ús

```
Escriu una lletra:
a
Escriu una frase o 'fi' per acabar:
Anna va a casa
Aquesta frase té 5 repeticions de la lletra 'a'
La frase actual amb més repeticions és: Anna va a casa
Escriu una frase o 'fi' per acabar:
Avió aeri
Aquesta frase té 4 repeticions de la lletra 'a'
La frase actual amb més repeticions és: Anna va a casa
Escriu una frase o 'fi' per acabar:
fi
La frase amb més repeticions és: Anna va a casa
El nombre de repeticions és: 5
```

## Característiques

- Compatible amb majúscules i minúscules.
- Permet introduir frases repetidament.
- Mostra resultats després de cada frase.
- Finalitza amb la paraula `fi`.

## Requisits

- Java JDK 8 o superior.
- Consola o IDE per executar programes Java.