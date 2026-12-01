.class public Le/a/a/f$a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/f$a;-><init>(Le/a/a/f;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/f$a;


# direct methods
.method public constructor <init>(Le/a/a/f$a;Le/a/a/f;)V
    .locals 0

    iput-object p1, p0, Le/a/a/f$a$a;->b:Le/a/a/f$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    sget-boolean p1, Le/a/a/f;->g:Z

    if-nez p1, :cond_0

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Le/a/a/f;->g:Z

    .line 3
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/f$a$a;->b:Le/a/a/f$a;

    iget-object v0, v0, Le/a/a/f$a;->x:Le/a/a/f;

    .line 4
    iget-object v0, v0, Le/a/a/f;->e:Landroid/content/Context;

    .line 5
    const-class v1, Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, Le/a/a/f$a$a;->b:Le/a/a/f$a;

    iget-object v1, v0, Le/a/a/f$a;->x:Le/a/a/f;

    .line 6
    iget-object v1, v1, Le/a/a/f;->d:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$a0;->e()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le/a/a/c;

    .line 8
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    const-string v1, "bookName"

    .line 9
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/f$a$a;->b:Le/a/a/f$a;

    iget-object v0, v0, Le/a/a/f$a;->x:Le/a/a/f;

    .line 10
    iget v0, v0, Le/a/a/f;->c:I

    const-string v1, "cameFrom"

    .line 11
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    iget-object v0, p0, Le/a/a/f$a$a;->b:Le/a/a/f$a;

    iget-object v0, v0, Le/a/a/f$a;->x:Le/a/a/f;

    .line 12
    iget-object v0, v0, Le/a/a/f;->e:Landroid/content/Context;

    .line 13
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
