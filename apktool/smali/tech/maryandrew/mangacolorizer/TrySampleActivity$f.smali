.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$f;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$f;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->onBackPressed()V

    return-void
.end method
