/*
 * Use of this source code is governed by the MIT license that can be
 * found in the LICENSE file.
 */

package org.toml.ide.intentions;

import consulo.codeEditor.Editor;
import consulo.language.editor.intention.IntentionContext;
import consulo.language.editor.intention.SingleFixIntentionTool;
import consulo.language.psi.PsiElement;
import consulo.localize.LocalizeValue;
import consulo.project.Project;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

/**
 * A base class for implementing intentions: actions available via "light bulb" / `Alt+Enter`.
 * <p>
 * The cool thing about intentions is their UX: there is a huge number of intentions,
 * and they all can be invoked with a single `Alt + Enter` shortcut. This is possible
 * because at the position of the cursor only small number of intentions is applicable.
 * <p>
 * So, intentions consists of two functions: findApplicableContext functions determines
 * if the intention can be applied at the given position, it is used to populate "light bulb" list.
 * invoke is called when the user selects the intention from the list and must apply the changes.
 * <p>
 * The context collected by findApplicableContext is gathered into Ctx object and is passed to
 * invoke. In general, invoke should be infallible: if you need to check if some element is not
 * null, do this in findApplicableContext and pass the element via the context.
 * <p>
 * findApplicableContext is executed under a read action, and invoke under a write action.
 *
 * @param <Ctx> The context type
 */
public abstract class TomlElementBaseIntentionAction<Ctx> extends SingleFixIntentionTool {

    /**
     * Return null if the intention is not applicable, otherwise collect and return
     * all the necessary info to actually apply the intention.
     */
    @Nullable
    protected abstract Ctx findApplicableContext(@Nonnull Project project, @Nonnull Editor editor, @Nonnull PsiElement element);

    protected abstract void invoke(@Nonnull Project project, @Nonnull Editor editor, @Nonnull Ctx ctx);

    @Override
    @Nullable
    protected final LocalizeValue getFixName(@Nonnull IntentionContext context) {
        return findContext(context) == null ? null : getName();
    }

    @Override
    protected final void applyFix(@Nonnull IntentionContext context) {
        Ctx ctx = findContext(context);
        if (ctx == null) {
            return;
        }
        invoke(context.project(), context.editor(), ctx);
    }

    /**
     * Asks for the element to the right of the caret, then for the one to the left.
     */
    @Nullable
    private Ctx findContext(@Nonnull IntentionContext context) {
        if (!IntentionContext.canModify(context.file())) {
            return null;
        }
        PsiElement right = context.findLeaf();
        if (right == null) {
            return null;
        }
        Ctx ctx = findApplicableContext(context.project(), context.editor(), right);
        if (ctx != null) {
            return ctx;
        }
        PsiElement left = context.file().findElementAt(context.offset() - 1);
        return left == null ? null : findApplicableContext(context.project(), context.editor(), left);
    }
}
