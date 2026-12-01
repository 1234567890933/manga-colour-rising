.class public Ltech/maryandrew/mangacolorizer/BookActivity$f$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity$f;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity$f;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity$f;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity$f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 5

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity$f;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object p2, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 2
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    .line 3
    iget-object v0, p2, Le/a/a/c;->c:Ljava/io/File;

    .line 4
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    array-length v3, v1

    if-ge v2, v3, :cond_0

    new-instance v3, Ljava/io/File;

    aget-object v4, v1, v2

    invoke-direct {v3, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    invoke-static {p2, p1}, Ltech/maryandrew/mangacolorizer/Utils;->p(Le/a/a/c;Landroid/content/Context;)Z

    invoke-static {p1}, Ltech/maryandrew/mangacolorizer/Utils;->o(Landroid/content/Context;)V

    .line 5
    iget-object p2, p2, Le/a/a/c;->a:Ljava/lang/String;

    .line 6
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->l:Le/a/a/c;

    .line 7
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    if-ne p2, v0, :cond_1

    const/4 p2, 0x0

    .line 8
    invoke-static {p2, p1}, Ltech/maryandrew/mangacolorizer/Utils;->s(Le/a/a/c;Landroid/content/Context;)V

    .line 9
    :cond_1
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity$f;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    const/4 p2, 0x1

    .line 10
    iput-boolean p2, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    .line 11
    sput-boolean p2, Le/a/a/f;->g:Z

    .line 12
    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/BookActivity;->z()V

    .line 13
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$f$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity$f;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity$f;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/BookActivity;->onBackPressed()V

    return-void
.end method
