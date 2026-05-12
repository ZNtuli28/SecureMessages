/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package securemessages;

/**
 *
 * @author POL_1_G1B-06
 */

public class MessageEncryptor {
    private String myEncryptedMessage;

    public MessageEncryptor(String thePlainMessage) {
        myEncryptedMessage = "";
        
        for (int position = 0; position < thePlainMessage.length(); position++) {
            char currentChar = thePlainMessage.charAt(position);
            
            if (Character.isLetter(currentChar)) {
                int asciiValue = (int) currentChar;
                
                if ((asciiValue >= 88 && asciiValue <= 90) || (asciiValue >= 120 && asciiValue <= 122)) {
                    asciiValue = asciiValue - 23;
                } else {
                    asciiValue = asciiValue + 3;
                }
                
                char newChar = (char) asciiValue;
                myEncryptedMessage = myEncryptedMessage + newChar;
            } else {
                myEncryptedMessage = myEncryptedMessage + currentChar;
            }
        }
    }

    public String getEncryptedMessage() {
        return myEncryptedMessage;
    }
}
