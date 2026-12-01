.class public Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;
.super Lb/b/c/g;
.source ""


# static fields
.field public static o:Z = false


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 3

    const/4 v0, 0x0

    sput-boolean v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->k0:Z

    sget-boolean v1, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;->o:Z

    if-eqz v1, :cond_0

    const v1, 0x7f1200b6

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    new-instance v0, Landroid/content/Intent;

    const-class v1, Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x14000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    .line 1
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 2
    iget-object v1, v1, Le/a/a/c;->a:Ljava/lang/String;

    const-string v2, "bookName"

    .line 3
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->g:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 4

    const/4 v0, 0x0

    sput-boolean v0, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;->o:Z

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d0039

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    const p1, 0x7f0a01a2

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    new-instance v1, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$a;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;)V

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f0a00fb

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    const v1, 0x7f0a00fa

    invoke-virtual {p0, v1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    invoke-static {p0}, Lc/b/a/b;->e(Lb/m/b/p;)Lc/b/a/h;

    move-result-object v2

    invoke-virtual {v2}, Lc/b/a/h;->l()Lc/b/a/g;

    move-result-object v2

    const/high16 v3, 0x7f110000

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/b/a/g;->u(Ljava/lang/Integer;)Lc/b/a/g;

    move-result-object v2

    invoke-virtual {v2, v1}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    invoke-static {p0}, Lc/b/a/b;->e(Lb/m/b/p;)Lc/b/a/h;

    move-result-object v1

    invoke-virtual {v1}, Lc/b/a/h;->l()Lc/b/a/g;

    move-result-object v1

    const v2, 0x7f110001

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/b/a/g;->u(Ljava/lang/Integer;)Lc/b/a/g;

    move-result-object v1

    invoke-virtual {v1, p1}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    const p1, 0x7f0a008c

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    new-instance v1, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$b;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;)V

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 p1, 0x3

    new-array v1, p1, [I

    fill-array-data v1, :array_0

    :goto_0
    if-ge v0, p1, :cond_0

    aget v2, v1, v0

    :try_start_0
    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    invoke-virtual {v2}, Ljava/lang/Exception;->printStackTrace()V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void

    nop

    :array_0
    .array-data 4
        0x7f0a01cc
        0x7f0a01da
        0x7f0a0098
    .end array-data
.end method
