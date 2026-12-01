.class public Ltech/maryandrew/mangacolorizer/BookActivity$a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity$a;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity$a;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity$a;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a$a;->b:Ltech/maryandrew/mangacolorizer/BookActivity$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a$a;->b:Ltech/maryandrew/mangacolorizer/BookActivity$a;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    const-class v1, Ltech/maryandrew/mangacolorizer/MainActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "fragId"

    const/4 v1, 0x2

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const v0, 0x10008000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a$a;->b:Ltech/maryandrew/mangacolorizer/BookActivity$a;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
