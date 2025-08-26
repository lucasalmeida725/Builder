package builders;

import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public interface IBuilder {
void setCartype(Cartype type);
void setassenst( int assenst);
void setTrasmission(Trasmission transmission);
void setEngine(Engine engine);
}
