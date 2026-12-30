/*
 * Copyright 2013-2026 consulo.io
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.toml.ide.formatter.settings;

import consulo.annotation.component.ExtensionImpl;
import consulo.language.Language;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import consulo.toml.localize.TomlLocalize;
import org.toml.lang.TomlLanguage;
import org.toml.lang.psi.TomlFileType;

import java.util.List;

/**
 * @author VISTALL
 * @since 2026-12-28
 */
@ExtensionImpl
public class TomlCodeStyleProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return TomlLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        // the formatter makes no continuation indents
        description.indents(List.of(
            StandardCodeStyle.USE_TAB_CHARACTER,
            StandardCodeStyle.SMART_TABS,
            StandardCodeStyle.TAB_SIZE,
            StandardCodeStyle.INDENT_SIZE,
            StandardCodeStyle.KEEP_INDENTS_ON_EMPTY_LINES
        ));
        description.page(StandardCodeStylePages.INDENTS).sample(TomlLocalize.codestyleSample(), TomlFileType.INSTANCE);
    }
}
