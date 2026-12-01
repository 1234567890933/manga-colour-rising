.class public Le/a/a/j$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/j;->P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;)V
    .locals 0

    iput-object p1, p0, Le/a/a/j$b;->b:Le/a/a/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/j$b;->b:Le/a/a/j;

    invoke-virtual {v0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    const-class v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, Le/a/a/j$b;->b:Le/a/a/j;

    .line 1
    iget-object v0, v0, Le/a/a/j;->g0:Le/a/a/c;

    .line 2
    iget v0, v0, Le/a/a/c;->b:I

    add-int/lit8 v0, v0, -0x1

    const-string v1, "pageNo"

    .line 3
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/j$b;->b:Le/a/a/j;

    iget-object v1, v0, Le/a/a/j;->U:Ljava/util/HashMap;

    .line 4
    iget-object v0, v0, Le/a/a/j;->g0:Le/a/a/c;

    .line 5
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    .line 6
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/Serializable;

    const-string v1, "totalPages"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/j$b;->b:Le/a/a/j;

    .line 7
    iget-object v0, v0, Le/a/a/j;->g0:Le/a/a/c;

    .line 8
    iget-object v0, v0, Le/a/a/c;->c:Ljava/io/File;

    .line 9
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "parentDir"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/j$b;->b:Le/a/a/j;

    invoke-virtual {v0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
