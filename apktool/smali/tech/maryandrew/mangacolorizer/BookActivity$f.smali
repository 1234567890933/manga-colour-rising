.class public Ltech/maryandrew/mangacolorizer/BookActivity$f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    new-instance p1, Lb/b/c/d$a;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p1, v0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    const v2, 0x7f120042

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " : \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 2
    iget-object v1, v1, Le/a/a/c;->a:Ljava/lang/String;

    const-string v2, "\" ?"

    .line 3
    invoke-static {v0, v1, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    const v0, 0x7f0800a1

    .line 5
    iput v0, v1, Landroidx/appcompat/app/AlertController$b;->c:I

    const v0, 0x7f120043

    .line 6
    invoke-virtual {p1, v0}, Lb/b/c/d$a;->e(I)Lb/b/c/d$a;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity$f;)V

    const v1, 0x7f1200e5

    invoke-virtual {p1, v1, v0}, Lb/b/c/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$f$a;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$f$a;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity$f;)V

    const v1, 0x7f12009d

    invoke-virtual {p1, v1, v0}, Lb/b/c/d$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {p1}, Lb/b/c/d$a;->f()Lb/b/c/d;

    return-void
.end method
