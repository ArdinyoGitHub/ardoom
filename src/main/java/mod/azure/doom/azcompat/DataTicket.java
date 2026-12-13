package mod.azure.doom.azcompat;

/** Typed key for {@link AnimationState#getData}. */
public final class DataTicket<D> {

    private final String id;

    public DataTicket(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "DataTicket[" + id + "]";
    }
}
