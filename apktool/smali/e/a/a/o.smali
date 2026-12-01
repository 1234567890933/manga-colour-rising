.class public Le/a/a/o;
.super Lb/m/b/m;
.source ""


# instance fields
.field public U:Lcom/google/android/material/switchmaterial/SwitchMaterial;

.field public V:Lcom/google/android/material/switchmaterial/SwitchMaterial;

.field public W:Lcom/google/android/material/switchmaterial/SwitchMaterial;

.field public X:Landroid/widget/RelativeLayout;

.field public Y:Landroid/widget/RelativeLayout;

.field public Z:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/m/b/m;-><init>()V

    return-void
.end method


# virtual methods
.method public M(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/m;->M(Landroid/os/Bundle;)V

    .line 1
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    if-eqz p1, :cond_0

    const-string v0, "param1"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 3
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    const-string v0, "param2"

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    const p3, 0x7f0d003a

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object p2

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    invoke-static {p2, p3}, Ltech/maryandrew/mangacolorizer/Utils;->u(Lb/m/b/p;Landroid/content/Context;)V

    const p2, 0x7f0a01f1

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/switchmaterial/SwitchMaterial;

    iput-object p2, p0, Le/a/a/o;->U:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    const p2, 0x7f0a01f0

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/switchmaterial/SwitchMaterial;

    iput-object p2, p0, Le/a/a/o;->V:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    const p2, 0x7f0a01f2

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/switchmaterial/SwitchMaterial;

    iput-object p2, p0, Le/a/a/o;->W:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    const p2, 0x7f0a008b

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/RelativeLayout;

    iput-object p2, p0, Le/a/a/o;->X:Landroid/widget/RelativeLayout;

    const p2, 0x7f0a007e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/RelativeLayout;

    iput-object p2, p0, Le/a/a/o;->Z:Landroid/widget/RelativeLayout;

    const p2, 0x7f0a007d

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/RelativeLayout;

    iput-object p2, p0, Le/a/a/o;->Y:Landroid/widget/RelativeLayout;

    iget-object p2, p0, Le/a/a/o;->Z:Landroid/widget/RelativeLayout;

    new-instance p3, Le/a/a/o$a;

    invoke-direct {p3, p0}, Le/a/a/o$a;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p2, p0, Le/a/a/o;->X:Landroid/widget/RelativeLayout;

    new-instance p3, Le/a/a/o$b;

    invoke-direct {p3, p0}, Le/a/a/o$b;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p2, p0, Le/a/a/o;->Y:Landroid/widget/RelativeLayout;

    new-instance p3, Le/a/a/o$c;

    invoke-direct {p3, p0}, Le/a/a/o$c;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Le/a/a/o;->y0()V

    iget-object p2, p0, Le/a/a/o;->W:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    new-instance p3, Le/a/a/o$d;

    invoke-direct {p3, p0}, Le/a/a/o$d;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p2, p0, Le/a/a/o;->U:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    new-instance p3, Le/a/a/o$e;

    invoke-direct {p3, p0}, Le/a/a/o$e;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p2, p0, Le/a/a/o;->V:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    new-instance p3, Le/a/a/o$f;

    invoke-direct {p3, p0}, Le/a/a/o$f;-><init>(Le/a/a/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-object p1
.end method

.method public final y0()V
    .locals 5

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/16 v2, 0x10

    if-eq v0, v2, :cond_1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Le/a/a/o;->U:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Lb/b/i/u0;->setChecked(Z)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Le/a/a/o;->U:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    invoke-virtual {v0, v1}, Lb/b/i/u0;->setChecked(Z)V

    :goto_0
    iget-object v0, p0, Le/a/a/o;->V:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v2

    .line 1
    sget-boolean v3, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const-string v3, "shared preferences"

    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v4, "isSortingPages"

    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    sput-boolean v2, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    .line 2
    invoke-virtual {v0, v2}, Lb/b/i/u0;->setChecked(Z)V

    iget-object v0, p0, Le/a/a/o;->W:Lcom/google/android/material/switchmaterial/SwitchMaterial;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v2

    .line 3
    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "isConvertingToHighRes"

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    sput-boolean v1, Ltech/maryandrew/mangacolorizer/Utils;->u:Z

    .line 4
    invoke-virtual {v0, v1}, Lb/b/i/u0;->setChecked(Z)V

    return-void
.end method
