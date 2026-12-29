package co.anbora.labs.sqlfluff.ide.ui

import co.anbora.labs.sqlfluff.ide.toolchain.LinterExecutionService
import com.intellij.openapi.ui.DialogPanel
import com.intellij.ui.components.JBCheckBox
import com.intellij.ui.dsl.builder.panel
import java.util.function.Consumer

class ExecutionModeView(
    val changeListener: Consumer<Boolean>,
    private val settings: LinterExecutionService
) {

    private lateinit var defaultModeCheckBox: JBCheckBox

    init {
        createUI()
    }

    private fun createUI() {
        defaultModeCheckBox = JBCheckBox("Default")

        defaultModeCheckBox.addActionListener {
            changeListener.accept(defaultModeCheckBox.isSelected)
        }
    }

    fun getComponent(): DialogPanel {
        return panel {
            group("Execution Mode") {
                buttonsGroup {
                    twoColumnsRow({
                        cell(defaultModeCheckBox)
                    }, {
                        contextHelp("Dangerous don't enable if you are using DBT")
                    })
                }
            }
        }
    }

    fun selectExecution(onSave: Boolean) {
        defaultModeCheckBox.isSelected = onSave
    }

    fun reset() {
        selectExecution(settings.defaultMode)
    }
}