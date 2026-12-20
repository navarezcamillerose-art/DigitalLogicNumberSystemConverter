/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal.coding.task;
import java.math.BigInteger;
/**
 *
 * @author THIS
 */
public class NumberSystemConverter {
   
   // 1. PRIVATE ATTRIBUTES (ENCAPSULATION)
    private String inputValue;
    private int sourceBase;
    private int bitWidth;

    // 2. DEFAULT CONSTRUCTOR
    public NumberSystemConverter() {
        setSourceBase(10);
        setBitWidth(8);
        setInputValue("0");
    }

    // 3. PARAMETERIZED CONSTRUCTOR
    public NumberSystemConverter(String inputValue,
                                 int sourceBase, int bitWidth) {
        setSourceBase(sourceBase);
        setBitWidth(bitWidth);
        setInputValue(inputValue);
    }

    // 4. VALIDATED SETTERS

    public void setInputValue(String inputValue) {
        try {
            if (inputValue == null || inputValue.trim().isEmpty()) {
                throw new NumberFormatException();
            }

            String cleanedValue = inputValue.trim();

            // Validate using the selected number base
            new BigInteger(cleanedValue, sourceBase);

            this.inputValue = cleanedValue;

        } catch (NumberFormatException e) {
            System.out.println(
                "Error: Invalid number for the selected base. "
                + "Defaulting to 0."
            );
            this.inputValue = "0";
        }
    }

    public void setSourceBase(int sourceBase) {
        if (sourceBase == 2 || sourceBase == 8
                || sourceBase == 10 || sourceBase == 16) {
            this.sourceBase = sourceBase;
        } else {
            System.out.println(
                "Error: Base must be 2, 8, 10, or 16. "
                + "Defaulting to 10."
            );
            this.sourceBase = 10;
        }
    }

    public void setBitWidth(int bitWidth) {
        if (bitWidth == 8 || bitWidth == 16) {
            this.bitWidth = bitWidth;
        } else {
            System.out.println(
                "Error: Bit width must be 8 or 16. "
                + "Defaulting to 8."
            );
            this.bitWidth = 8;
        }
    }

    // 5. GETTERS

    public String getInputValue() {
        return inputValue;
    }

    public int getSourceBase() {
        return sourceBase;
    }

    public int getBitWidth() {
        return bitWidth;
    }

    // 6. CONVERT INPUT TO DECIMAL
    public BigInteger toDecimal() {
        return new BigInteger(inputValue, sourceBase);
    }

    // 7. CONVERT TO ANY NUMBER BASE
    public String convertToBase(int targetBase) {
        if (targetBase != 2 && targetBase != 8
                && targetBase != 10 && targetBase != 16) {
            return "Invalid Base";
        }

        return toDecimal().toString(targetBase).toUpperCase();
    }

    // 8. SIGNED RANGE MINIMUM
    public BigInteger getMinimumValue(int bits) {
        if (bits != 8 && bits != 16) {
            throw new IllegalArgumentException(
                "Bit width must be 8 or 16."
            );
        }

        return BigInteger.ONE.shiftLeft(bits - 1).negate();
    }

    // 9. SIGNED RANGE MAXIMUM
    public BigInteger getMaximumValue(int bits) {
        if (bits != 8 && bits != 16) {
            throw new IllegalArgumentException(
                "Bit width must be 8 or 16."
            );
        }

        return BigInteger.ONE.shiftLeft(bits - 1)
                .subtract(BigInteger.ONE);
    }

    // 10. SIGNED OVERFLOW CHECKER
    public boolean fitsSignedRange(BigInteger value, int bits) {
        if (value == null || (bits != 8 && bits != 16)) {
            return false;
        }

        return value.compareTo(getMinimumValue(bits)) >= 0
                && value.compareTo(getMaximumValue(bits)) <= 0;
    }

    // 11. TWO'S COMPLEMENT CONVERTER
    public String getTwosComplement(int bits) {

        if (bits != 8 && bits != 16) {
            return "Invalid Bit Width";
        }

        BigInteger decimalValue = toDecimal();

        if (!fitsSignedRange(decimalValue, bits)) {
            return "OVERFLOW - Cannot Represent";
        }

        // Convert negative values into their bit pattern
        BigInteger modulus = BigInteger.ONE.shiftLeft(bits);
        BigInteger binaryValue = decimalValue.mod(modulus);

        String binary = binaryValue.toString(2);

        // Add leading zeros to complete the bit width
        while (binary.length() < bits) {
            binary = "0" + binary;
        }

        return binary;
    }

    // 12. PARAMETRIC SWEEP USING AN ARRAY
    public BigInteger[] generateSweepValues() {

        BigInteger center = toDecimal();
        BigInteger[] values = new BigInteger[5];

        // Test values from center - 2 to center + 2
        for (int i = 0; i < values.length; i++) {
            values[i] = center.add(
                BigInteger.valueOf(i - 2)
            );
        }

        return values;
    }

    // 13. GET BINARY REPRESENTATION
    public String getBinary() {
        return convertToBase(2);
    }

    // 14. GET OCTAL REPRESENTATION
    public String getOctal() {
        return convertToBase(8);
    }

    // 15. GET HEXADECIMAL REPRESENTATION
    public String getHexadecimal() {
        return convertToBase(16);
    }    
    
}
