/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.syspoo.utils;

/**
 *
 * @author DELL
 */
import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.PlainDocument;

/**
 * Componente JTextField que solo permite la entrada de dígitos numéricos.
 */
public class NumericTextField extends JTextField {

    public NumericTextField() {
        // Obtener el documento de texto del campo
        PlainDocument doc = (PlainDocument) this.getDocument();
        
        // Aplicar nuestro filtro de documento personalizado
        doc.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                // Solo permitimos la inserción si el texto consiste en dígitos
                if (string != null && string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                // Solo permitimos el reemplazo si el texto consiste en dígitos
                if (text != null && text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });
    }
}