.class public Le/a/a/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Le/a/a/q;


# direct methods
.method public constructor <init>(Le/a/a/q;I)V
    .locals 0

    iput-object p1, p0, Le/a/a/p;->c:Le/a/a/q;

    iput p2, p0, Le/a/a/p;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    sget-boolean p1, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    if-eqz p1, :cond_0

    .line 2
    new-instance p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p1}, Ltech/maryandrew/mangacolorizer/AddFileActivity;-><init>()V

    iget-object p1, p0, Le/a/a/p;->c:Le/a/a/q;

    .line 3
    iget-object p1, p1, Le/a/a/q;->e:Landroid/content/Context;

    .line 4
    iget v0, p0, Le/a/a/p;->b:I

    invoke-static {p1, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->D(Landroid/content/Context;I)V

    return-void

    :cond_0
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/p;->c:Le/a/a/q;

    .line 5
    iget-object v0, v0, Le/a/a/q;->e:Landroid/content/Context;

    .line 6
    const-class v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget v0, p0, Le/a/a/p;->b:I

    const-string v1, "pageNo"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 7
    sget v0, Le/a/a/q;->f:I

    const-string v1, "totalPages"

    .line 8
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    iget-object v1, p0, Le/a/a/p;->c:Le/a/a/q;

    .line 9
    iget-object v1, v1, Le/a/a/q;->c:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(I)V

    iget-object v0, p0, Le/a/a/p;->c:Le/a/a/q;

    .line 11
    iget-object v0, v0, Le/a/a/q;->d:Ljava/io/File;

    .line 12
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "parentDir"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/p;->c:Le/a/a/q;

    .line 13
    iget-object v0, v0, Le/a/a/q;->e:Landroid/content/Context;

    .line 14
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
