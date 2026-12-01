.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 1
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    new-instance v0, Lc/d/e/i;

    invoke-direct {v0}, Lc/d/e/i;-><init>()V

    const/4 v1, 0x0

    const-string v2, "showSelectionWarning"

    invoke-interface {p1, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Le/a/a/u;

    invoke-direct {v1}, Le/a/a/u;-><init>()V

    .line 2
    iget-object v1, v1, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 3
    invoke-virtual {v0, p1, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, v1}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    :goto_0
    sput-boolean p1, Ltech/maryandrew/mangacolorizer/Utils;->c:Z

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 5
    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Y:Landroid/widget/TextView;

    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Le/a/a/n;

    invoke-direct {v0}, Le/a/a/n;-><init>()V

    invoke-virtual {p1}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object p1

    const-string v1, "example dialog"

    invoke-virtual {v0, p1, v1}, Lb/m/b/l;->C0(Lb/m/b/c0;Ljava/lang/String;)V

    goto :goto_1

    .line 7
    :cond_1
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 8
    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Y:Landroid/widget/TextView;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B()V

    :goto_1
    return-void
.end method
