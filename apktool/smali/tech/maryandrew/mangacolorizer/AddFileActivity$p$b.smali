.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$p;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    const/4 v0, 0x0

    .line 1
    sput-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    .line 2
    :try_start_0
    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    .line 3
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 4
    iget-object v1, v1, Le/a/a/c;->a:Ljava/lang/String;

    .line 5
    sget-object v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 6
    invoke-virtual {v2}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v2

    array-length v2, v2

    .line 7
    sget-object v3, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :catch_0
    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->t:Landroid/widget/TextView;

    const v2, 0x7f12009a

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    sget-object v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    const/16 v3, 0x8

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 9
    invoke-static {}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A()V

    .line 10
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sput-object v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const-string v3, ""

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 13
    invoke-static {v1, v0}, Lb/b/c/d;->c(Landroid/content/Context;I)I

    move-result v2

    .line 14
    new-instance v3, Landroid/view/ContextThemeWrapper;

    invoke-static {v1, v2}, Lb/b/c/d;->c(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v3, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    const-string v1, "layout_inflater"

    .line 15
    invoke-virtual {v3, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/LayoutInflater;

    .line 16
    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-boolean v2, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->R:Z

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    return-void

    :cond_0
    sget-boolean v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->k0:Z

    if-eqz v2, :cond_1

    sput-boolean v3, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;->o:Z

    return-void

    :cond_1
    sput-boolean v3, Ltech/maryandrew/mangacolorizer/BookActivity;->F:Z

    const v2, 0x7f1200b6

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const-class v2, Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x14000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    .line 17
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 18
    iget-object v1, v1, Le/a/a/c;->a:Ljava/lang/String;

    const-string v2, "bookName"

    .line 19
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$b;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
