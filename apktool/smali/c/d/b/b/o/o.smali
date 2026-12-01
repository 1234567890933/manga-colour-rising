.class public final Lc/d/b/b/o/o;
.super Lb/m/b/l;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Lb/m/b/l;"
    }
.end annotation


# static fields
.field public static final synthetic B0:I


# instance fields
.field public A0:Landroid/widget/Button;

.field public final k0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Lc/d/b/b/o/q<",
            "-TS;>;>;"
        }
    .end annotation
.end field

.field public final l0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field public final m0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnCancelListener;",
            ">;"
        }
    .end annotation
.end field

.field public final n0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field

.field public o0:I

.field public p0:Lc/d/b/b/o/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/b/o/d<",
            "TS;>;"
        }
    .end annotation
.end field

.field public q0:Lc/d/b/b/o/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/b/o/x<",
            "TS;>;"
        }
    .end annotation
.end field

.field public r0:Lc/d/b/b/o/a;

.field public s0:Lc/d/b/b/o/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/b/o/g<",
            "TS;>;"
        }
    .end annotation
.end field

.field public t0:I

.field public u0:Ljava/lang/CharSequence;

.field public v0:Z

.field public w0:I

.field public x0:Landroid/widget/TextView;

.field public y0:Lcom/google/android/material/internal/CheckableImageButton;

.field public z0:Lc/d/b/b/y/g;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/m/b/l;-><init>()V

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/b/o/o;->k0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/b/o/o;->l0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/b/o/o;->m0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/b/o/o;->n0:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static D0(Landroid/content/Context;)I
    .locals 6

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const v0, 0x7f0700ea

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v0

    .line 1
    invoke-static {}, Lc/d/b/b/o/a0;->d()Ljava/util/Calendar;

    move-result-object v1

    const/4 v2, 0x5

    const/4 v3, 0x1

    .line 2
    invoke-virtual {v1, v2, v3}, Ljava/util/Calendar;->set(II)V

    invoke-static {v1}, Lc/d/b/b/o/a0;->b(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v1

    const/4 v4, 0x2

    invoke-virtual {v1, v4}, Ljava/util/Calendar;->get(I)I

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    const/4 v5, 0x7

    invoke-virtual {v1, v5}, Ljava/util/Calendar;->getMaximum(I)I

    move-result v5

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->getActualMaximum(I)I

    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeInMillis()J

    const v1, 0x7f0700f0

    .line 3
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    const v2, 0x7f0700fe

    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p0

    mul-int/2addr v0, v4

    mul-int/2addr v1, v5

    add-int/2addr v1, v0

    sub-int/2addr v5, v3

    mul-int/2addr v5, p0

    add-int/2addr v5, v1

    return v5
.end method

.method public static E0(Landroid/content/Context;)Z
    .locals 1

    const v0, 0x101020d

    invoke-static {p0, v0}, Lc/d/b/b/o/o;->F0(Landroid/content/Context;I)Z

    move-result p0

    return p0
.end method

.method public static F0(Landroid/content/Context;I)Z
    .locals 3

    const-class v0, Lc/d/b/b/o/g;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f040230

    invoke-static {p0, v1, v0}, Lc/d/b/b/a;->y(Landroid/content/Context;ILjava/lang/String;)I

    move-result v0

    const/4 v1, 0x1

    new-array v1, v1, [I

    const/4 v2, 0x0

    aput p1, v1, v2

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    invoke-virtual {p0, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    return p1
.end method


# virtual methods
.method public final G0()V
    .locals 7

    invoke-virtual {p0}, Lb/m/b/m;->m0()Landroid/content/Context;

    move-result-object v0

    .line 1
    iget v1, p0, Lc/d/b/b/o/o;->o0:I

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    invoke-interface {v1, v0}, Lc/d/b/b/o/d;->g(Landroid/content/Context;)I

    move-result v1

    .line 2
    :goto_0
    iget-object v0, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    iget-object v2, p0, Lc/d/b/b/o/o;->r0:Lc/d/b/b/o/a;

    .line 3
    new-instance v3, Lc/d/b/b/o/g;

    invoke-direct {v3}, Lc/d/b/b/o/g;-><init>()V

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const-string v5, "THEME_RES_ID_KEY"

    invoke-virtual {v4, v5, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    const-string v6, "GRID_SELECTOR_KEY"

    invoke-virtual {v4, v6, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {v4, v0, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 4
    iget-object v2, v2, Lc/d/b/b/o/a;->e:Lc/d/b/b/o/s;

    const-string v6, "CURRENT_MONTH_KEY"

    .line 5
    invoke-virtual {v4, v6, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v3, v4}, Lb/m/b/m;->r0(Landroid/os/Bundle;)V

    .line 6
    iput-object v3, p0, Lc/d/b/b/o/o;->s0:Lc/d/b/b/o/g;

    iget-object v2, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v2}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    iget-object v3, p0, Lc/d/b/b/o/o;->r0:Lc/d/b/b/o/a;

    .line 7
    new-instance v4, Lc/d/b/b/o/r;

    invoke-direct {v4}, Lc/d/b/b/o/r;-><init>()V

    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v6, v5, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    const-string v1, "DATE_SELECTOR_KEY"

    invoke-virtual {v6, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v6, v0, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v4, v6}, Lb/m/b/m;->r0(Landroid/os/Bundle;)V

    goto :goto_1

    .line 8
    :cond_1
    iget-object v4, p0, Lc/d/b/b/o/o;->s0:Lc/d/b/b/o/g;

    :goto_1
    iput-object v4, p0, Lc/d/b/b/o/o;->q0:Lc/d/b/b/o/x;

    invoke-virtual {p0}, Lc/d/b/b/o/o;->H0()V

    invoke-virtual {p0}, Lb/m/b/m;->i()Lb/m/b/c0;

    move-result-object v0

    .line 9
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    const v0, 0x7f0a0158

    .line 10
    iget-object v2, p0, Lc/d/b/b/o/o;->q0:Lc/d/b/b/o/x;

    invoke-virtual {v1, v0, v2}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    .line 11
    iget-boolean v0, v1, Lb/m/b/k0;->g:Z

    if-nez v0, :cond_2

    .line 12
    iget-object v0, v1, Lb/m/b/a;->p:Lb/m/b/c0;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lb/m/b/c0;->D(Lb/m/b/c0$l;Z)V

    .line 13
    iget-object v0, p0, Lc/d/b/b/o/o;->q0:Lc/d/b/b/o/x;

    new-instance v1, Lc/d/b/b/o/o$c;

    invoke-direct {v1, p0}, Lc/d/b/b/o/o$c;-><init>(Lc/d/b/b/o/o;)V

    invoke-virtual {v0, v1}, Lc/d/b/b/o/x;->y0(Lc/d/b/b/o/w;)Z

    return-void

    .line 14
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This transaction is already being added to the back stack"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final H0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/b/o/d;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lc/d/b/b/o/o;->x0:Landroid/widget/TextView;

    const v2, 0x7f12007d

    invoke-virtual {p0, v2}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lc/d/b/b/o/o;->x0:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final I0(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v0

    invoke-virtual {p1}, Landroid/widget/ImageButton;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz v0, :cond_0

    const v0, 0x7f120096

    goto :goto_0

    :cond_0
    const v0, 0x7f120098

    :goto_0
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final M(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/l;->M(Landroid/os/Bundle;)V

    if-nez p1, :cond_0

    .line 1
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    :cond_0
    const-string v0, "OVERRIDE_THEME_RES_ID"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/b/b/o/o;->o0:I

    const-string v0, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/b/o/d;

    iput-object v0, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/b/o/a;

    iput-object v0, p0, Lc/d/b/b/o/o;->r0:Lc/d/b/b/o/a;

    const-string v0, "TITLE_TEXT_RES_ID_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/b/b/o/o;->t0:I

    const-string v0, "TITLE_TEXT_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/b/o/o;->u0:Ljava/lang/CharSequence;

    const-string v0, "INPUT_MODE_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lc/d/b/b/o/o;->w0:I

    return-void
.end method

.method public final P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    iget-boolean p3, p0, Lc/d/b/b/o/o;->v0:Z

    if-eqz p3, :cond_0

    const p3, 0x7f0d0063

    goto :goto_0

    :cond_0
    const p3, 0x7f0d0062

    :goto_0
    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    iget-boolean p3, p0, Lc/d/b/b/o/o;->v0:Z

    const v0, 0x7f0a0158

    if-eqz p3, :cond_1

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p2}, Lc/d/b/b/o/o;->D0(Landroid/content/Context;)I

    move-result v1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_1
    const p3, 0x7f0a0159

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p2}, Lc/d/b/b/o/o;->D0(Landroid/content/Context;)I

    move-result v2

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Lb/m/b/m;->m0()Landroid/content/Context;

    move-result-object p3

    .line 1
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v1, 0x7f070101

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    const v2, 0x7f070102

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v2

    add-int/2addr v2, v1

    const v1, 0x7f070100

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v1

    add-int/2addr v1, v2

    const v2, 0x7f0700f1

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    sget v4, Lc/d/b/b/o/t;->g:I

    const v5, 0x7f0700ec

    invoke-virtual {p3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    mul-int/2addr v5, v4

    add-int/2addr v4, v3

    const v3, 0x7f0700ff

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v3

    mul-int/2addr v3, v4

    add-int/2addr v3, v5

    const v4, 0x7f0700e9

    invoke-virtual {p3, v4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p3

    add-int/2addr v1, v2

    add-int/2addr v1, v3

    add-int/2addr v1, p3

    .line 2
    invoke-virtual {v0, v1}, Landroid/view/View;->setMinimumHeight(I)V

    :goto_1
    const p3, 0x7f0a0164

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Lc/d/b/b/o/o;->x0:Landroid/widget/TextView;

    .line 3
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    const p3, 0x7f0a0166

    .line 4
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/google/android/material/internal/CheckableImageButton;

    iput-object p3, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    const p3, 0x7f0a016a

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iget-object v1, p0, Lc/d/b/b/o/o;->u0:Ljava/lang/CharSequence;

    if-eqz v1, :cond_2

    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_2
    iget v1, p0, Lc/d/b/b/o/o;->t0:I

    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(I)V

    .line 5
    :goto_2
    iget-object p3, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    const-string v1, "TOGGLE_BUTTON_TAG"

    invoke-virtual {p3, v1}, Landroid/widget/ImageButton;->setTag(Ljava/lang/Object;)V

    iget-object p3, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 6
    new-instance v1, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    new-array v2, v0, [I

    const v3, 0x10100a0

    const/4 v4, 0x0

    aput v3, v2, v4

    const v3, 0x7f0800bb

    invoke-static {p2, v3}, Lb/b/d/a/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v2, v4, [I

    const v3, 0x7f0800bd

    invoke-static {p2, v3}, Lb/b/d/a/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 7
    invoke-virtual {p3, v1}, Lb/b/i/l;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p2, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    iget p3, p0, Lc/d/b/b/o/o;->w0:I

    if-eqz p3, :cond_3

    move p3, v0

    goto :goto_3

    :cond_3
    move p3, v4

    :goto_3
    invoke-virtual {p2, p3}, Lcom/google/android/material/internal/CheckableImageButton;->setChecked(Z)V

    iget-object p2, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    const/4 p3, 0x0

    invoke-static {p2, p3}, Lb/i/j/p;->p(Landroid/view/View;Lb/i/j/a;)V

    iget-object p2, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {p0, p2}, Lc/d/b/b/o/o;->I0(Lcom/google/android/material/internal/CheckableImageButton;)V

    iget-object p2, p0, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    new-instance p3, Lc/d/b/b/o/p;

    invoke-direct {p3, p0}, Lc/d/b/b/o/p;-><init>(Lc/d/b/b/o/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f0a00aa

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    iput-object p2, p0, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    iget-object p2, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    invoke-interface {p2}, Lc/d/b/b/o/d;->m()Z

    move-result p2

    if-eqz p2, :cond_4

    iget-object p2, p0, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    invoke-virtual {p2, v0}, Landroid/widget/Button;->setEnabled(Z)V

    goto :goto_4

    :cond_4
    iget-object p2, p0, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    invoke-virtual {p2, v4}, Landroid/widget/Button;->setEnabled(Z)V

    :goto_4
    iget-object p2, p0, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    const-string p3, "CONFIRM_BUTTON_TAG"

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    iget-object p2, p0, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    new-instance p3, Lc/d/b/b/o/o$a;

    invoke-direct {p3, p0}, Lc/d/b/b/o/o$a;-><init>(Lc/d/b/b/o/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f0a008f

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    const-string p3, "CANCEL_BUTTON_TAG"

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    new-instance p3, Lc/d/b/b/o/o$b;

    invoke-direct {p3, p0}, Lc/d/b/b/o/o$b;-><init>(Lc/d/b/b/o/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p1
.end method

.method public final d0(Landroid/os/Bundle;)V
    .locals 10

    invoke-super {p0, p1}, Lb/m/b/l;->d0(Landroid/os/Bundle;)V

    iget v0, p0, Lc/d/b/b/o/o;->o0:I

    const-string v1, "OVERRIDE_THEME_RES_ID"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    const-string v1, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    new-instance v0, Lc/d/b/b/o/a$b;

    iget-object v1, p0, Lc/d/b/b/o/o;->r0:Lc/d/b/b/o/a;

    invoke-direct {v0, v1}, Lc/d/b/b/o/a$b;-><init>(Lc/d/b/b/o/a;)V

    iget-object v1, p0, Lc/d/b/b/o/o;->s0:Lc/d/b/b/o/g;

    .line 1
    iget-object v1, v1, Lc/d/b/b/o/g;->Y:Lc/d/b/b/o/s;

    if-eqz v1, :cond_0

    .line 2
    iget-wide v1, v1, Lc/d/b/b/o/s;->g:J

    .line 3
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/b/o/a$b;->c:Ljava/lang/Long;

    .line 4
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    iget-object v2, v0, Lc/d/b/b/o/a$b;->d:Lc/d/b/b/o/a$c;

    const-string v3, "DEEP_COPY_VALIDATOR_KEY"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    new-instance v2, Lc/d/b/b/o/a;

    iget-wide v4, v0, Lc/d/b/b/o/a$b;->a:J

    invoke-static {v4, v5}, Lc/d/b/b/o/s;->n(J)Lc/d/b/b/o/s;

    move-result-object v5

    iget-wide v6, v0, Lc/d/b/b/o/a$b;->b:J

    invoke-static {v6, v7}, Lc/d/b/b/o/s;->n(J)Lc/d/b/b/o/s;

    move-result-object v6

    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Lc/d/b/b/o/a$c;

    iget-object v0, v0, Lc/d/b/b/o/a$b;->c:Ljava/lang/Long;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Lc/d/b/b/o/s;->n(J)Lc/d/b/b/o/s;

    move-result-object v0

    :goto_0
    move-object v8, v0

    const/4 v9, 0x0

    move-object v4, v2

    invoke-direct/range {v4 .. v9}, Lc/d/b/b/o/a;-><init>(Lc/d/b/b/o/s;Lc/d/b/b/o/s;Lc/d/b/b/o/a$c;Lc/d/b/b/o/s;Lc/d/b/b/o/a$a;)V

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 5
    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget v0, p0, Lc/d/b/b/o/o;->t0:I

    const-string v1, "TITLE_TEXT_RES_ID_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/b/b/o/o;->u0:Ljava/lang/CharSequence;

    const-string v1, "TITLE_TEXT_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    return-void
.end method

.method public e0()V
    .locals 9

    invoke-super {p0}, Lb/m/b/l;->e0()V

    invoke-virtual {p0}, Lb/m/b/l;->A0()Landroid/app/Dialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    iget-boolean v1, p0, Lc/d/b/b/o/o;->v0:Z

    if-eqz v1, :cond_0

    const/4 v1, -0x1

    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    iget-object v1, p0, Lc/d/b/b/o/o;->z0:Lc/d/b/b/y/g;

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_0
    const/4 v1, -0x2

    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    invoke-virtual {p0}, Lb/m/b/m;->y()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0700f2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v8

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1, v8, v8, v8, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    new-instance v2, Landroid/graphics/drawable/InsetDrawable;

    iget-object v4, p0, Lc/d/b/b/o/o;->z0:Lc/d/b/b/y/g;

    move-object v3, v2

    move v5, v8

    move v6, v8

    move v7, v8

    invoke-direct/range {v3 .. v8}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    new-instance v2, Lc/d/b/b/p/a;

    invoke-virtual {p0}, Lb/m/b/l;->A0()Landroid/app/Dialog;

    move-result-object v3

    invoke-direct {v2, v3, v1}, Lc/d/b/b/p/a;-><init>(Landroid/app/Dialog;Landroid/graphics/Rect;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    :goto_0
    invoke-virtual {p0}, Lc/d/b/b/o/o;->G0()V

    return-void
.end method

.method public f0()V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/o/o;->q0:Lc/d/b/b/o/x;

    .line 1
    iget-object v0, v0, Lc/d/b/b/o/x;->U:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->clear()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 3
    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->hide()V

    :cond_0
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/o/o;->m0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnCancelListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnCancelListener;->onCancel(Landroid/content/DialogInterface;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/o/o;->n0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Lb/m/b/m;->F:Landroid/view/View;

    .line 2
    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    :cond_1
    invoke-super {p0, p1}, Lb/m/b/l;->onDismiss(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public final z0(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 6

    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, Lb/m/b/m;->m0()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Lb/m/b/m;->m0()Landroid/content/Context;

    move-result-object v1

    .line 1
    iget v2, p0, Lc/d/b/b/o/o;->o0:I

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    invoke-interface {v2, v1}, Lc/d/b/b/o/d;->g(Landroid/content/Context;)I

    move-result v2

    .line 2
    :goto_0
    invoke-direct {p1, v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/b/o/o;->E0(Landroid/content/Context;)Z

    move-result v1

    iput-boolean v1, p0, Lc/d/b/b/o/o;->v0:Z

    const v1, 0x7f0400cb

    const-class v2, Lc/d/b/b/o/o;

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lc/d/b/b/a;->y(Landroid/content/Context;ILjava/lang/String;)I

    move-result v1

    new-instance v2, Lc/d/b/b/y/g;

    const/4 v3, 0x0

    const v4, 0x7f040230

    const v5, 0x7f130293

    invoke-direct {v2, v0, v3, v4, v5}, Lc/d/b/b/y/g;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    iput-object v2, p0, Lc/d/b/b/o/o;->z0:Lc/d/b/b/y/g;

    invoke-virtual {v2, v0}, Lc/d/b/b/y/g;->n(Landroid/content/Context;)V

    iget-object v0, p0, Lc/d/b/b/o/o;->z0:Lc/d/b/b/y/g;

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/b/y/g;->q(Landroid/content/res/ColorStateList;)V

    iget-object v0, p0, Lc/d/b/b/o/o;->z0:Lc/d/b/b/y/g;

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    .line 3
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Landroid/view/View;->getElevation()F

    move-result v1

    .line 4
    invoke-virtual {v0, v1}, Lc/d/b/b/y/g;->p(F)V

    return-object p1
.end method
