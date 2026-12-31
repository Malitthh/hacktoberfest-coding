package dailycoding.money;

import java.math.BigDecimal;
import java.util.List;

/**
 * A bill where the first units are cheap and each further block costs more. A larger use also has a larger fixed
 * charge. The prices are examples for practice and not the prices of today.
 */
public final class ElectricityBill {

    private static final BigDecimal TAX_PER_UNIT = new BigDecimal("0.25");
    private static final List<Block> BLOCKS = List.of(
            new Block(30, "44.86", "50"),
            new Block(60, "49.89", "100"),
            new Block(120, "51.95", "120"),
            new Block(180, "52.60", "130"),
            new Block(Integer.MAX_VALUE, "59.95", "150"));

    private ElectricityBill() {}

    public static BigDecimal forUnits(int units) {
        BigDecimal energy = BigDecimal.ZERO;
        BigDecimal fixedCharge = BLOCKS.get(0).fixedCharge;
        int counted = 0;
        for (Block block : BLOCKS) {
            int inThisBlock = Math.min(units, block.lastUnit) - counted;
            if (inThisBlock <= 0) {
                break;
            }
            energy = energy.add(block.price.multiply(BigDecimal.valueOf(inThisBlock)));
            fixedCharge = block.fixedCharge;
            counted += inThisBlock;
        }
        BigDecimal tax = TAX_PER_UNIT.multiply(BigDecimal.valueOf(units));
        return energy.add(tax).add(fixedCharge);
    }

    private record Block(int lastUnit, BigDecimal price, BigDecimal fixedCharge) {

        Block(int lastUnit, String price, String fixedCharge) {
            this(lastUnit, new BigDecimal(price), new BigDecimal(fixedCharge));
        }
    }
}
