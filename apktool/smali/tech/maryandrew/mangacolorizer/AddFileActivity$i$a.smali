.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity$i;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$i;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$i;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$i;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const-class v2, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    const/4 p1, 0x1

    sput-boolean p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->k0:Z

    return-void
.end method
