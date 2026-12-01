.class public Ltech/maryandrew/mangacolorizer/BookActivity$e;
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

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$e;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Lb/b/c/d$a;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$e;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p1, v0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$e;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 2
    iget-object v0, v0, Le/a/a/c;->c:Ljava/io/File;

    .line 3
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    const v0, 0x7f0800a6

    .line 5
    iput v0, v1, Landroidx/appcompat/app/AlertController$b;->c:I

    .line 6
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$e;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    const v1, 0x7f120053

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 7
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->e:Ljava/lang/CharSequence;

    .line 8
    new-instance v0, Ltech/maryandrew/mangacolorizer/BookActivity$e$a;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$e$a;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity$e;)V

    const v1, 0x7f120045

    invoke-virtual {p1, v1, v0}, Lb/b/c/d$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {p1}, Lb/b/c/d$a;->f()Lb/b/c/d;

    return-void
.end method
